package com.example.englishapp1;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.englishapp1.EssayEvaluator;  // 请根据你的包名调整

import java.util.List;

public class EssayActivity extends AppCompatActivity {

    private EditText etEssay;
    private TextView tvFeedback, tvPreviousEssays;
    private Button btnSubmit;
    private ListView lvEssays;  // 用于展示之前的作文列表
    private EssayEvaluator essayEvaluator;  // 声明一个 EssayEvaluator 对象

    private EssayDAO essayDAO;
    private int editingEssayId = -1;  // 当前正在编辑的作文 ID

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_essay);

        // 初始化 UI 组件
        etEssay = findViewById(R.id.etEssay);
        tvFeedback = findViewById(R.id.tvFeedback);
        lvEssays = findViewById(R.id.lvEssays);  // 作文列表
        btnSubmit = findViewById(R.id.btnSubmit);

        // 初始化 EssayDAO
        essayDAO = new EssayDAO(this);
        essayDAO.open();

        // 初始化 EssayEvaluator
        essayEvaluator = new EssayEvaluator();  // 初始化
        // 加载之前的作文
        loadPreviousEssays();



        // 提交按钮点击事件
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 获取用户输入的作文
                String essayText = etEssay.getText().toString().trim();
                // 打印日志，检查是否成功获取了作文内容
                Log.d("SubmitActivity", "获取的作文内容: " + essayText);

                // 如果作文不为空，则进行评估
                if (!essayText.isEmpty()) {
                    // 使用 EssayEvaluator 来评价作文
                      // 调用 evaluateEssay 方法

                    // 如果正在编辑作文，则更新作文
                    if (editingEssayId != -1) {
                        String feedback= essayEvaluator.evaluateEssay(essayText);
                        tvFeedback.setText(feedback);
                        essayDAO.updateEssay(editingEssayId, essayText);
                        tvFeedback.setText("作文已更新！");
                    } else {
                        String feedback= essayEvaluator.evaluateEssay(essayText); // 否则是新的作文，插入到数据库
                        essayDAO.insertEssay(essayText);
                        Log.d("SubmitActivity", "正在设置评语： " + feedback);
                        tvFeedback.setText(feedback);

                    }

                    // 清除输入框
                    etEssay.setText("");
                    // 重新加载之前的作文
                    loadPreviousEssays();

                    // 重置编辑模式
                    editingEssayId = -1;
                } else {
                    tvFeedback.setText("请输入作文内容！");
                }
            }
        });
    }



    // 加载之前的作文并显示
    private void loadPreviousEssays() {
        List<String> essays = essayDAO.getAllEssays();
        if (essays.isEmpty()) {
            tvFeedback.setText("没有找到之前的作文。");
        } else {
            // 用 ArrayAdapter 绑定作文列表
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, essays);
            lvEssays.setAdapter(adapter);

            // 设置列表点击事件，允许用户编辑之前的作文
            lvEssays.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                    // 弹出确认对话框，让用户选择是否编辑作文
                    showActionDialog(position);

                }
            });
        }
    }

    // 弹出对话框确认编辑
    private void showActionDialog(final int position) {
        final List<String> essays = essayDAO.getAllEssays();
        final String selectedEssay = essays.get(position);

        // 创建一个对话框
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("选择操作")
                .setItems(new String[]{"编辑", "删除", "取消"}, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        switch (which) {
                            case 0: // 编辑
                                // 设置编辑模式
                                etEssay.setText(selectedEssay);
                                editingEssayId = position + 1;  // 设置为正在编辑的作文 ID
                                tvFeedback.setText("正在编辑作文...");
                                break;
                            case 1: // 删除
                                // 弹出删除确认对话框
                                showDeleteDialog(position);
                                break;
                            case 2: // 取消
                                // 什么都不做
                                dialog.dismiss();
                                break;
                        }
                    }
                })
                .show();
    }


    private void showDeleteDialog(final int position) {
        final List<String> essays = essayDAO.getAllEssays();
        final String selectedEssay = essays.get(position);
        final int essayId = position + 1;  // 假设数据库中 ID 从 1 开始（你可以根据实际情况调整）

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("删除作文")
                .setMessage("确定要删除这篇作文吗？")
                .setPositiveButton("删除", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // 删除作文
                        essayDAO.deleteEssay(essayId);
                        Log.d("EssayDAO", "Deleting essay with ID: " + essayId);
                        Toast.makeText(EssayActivity.this, "作文已删除", Toast.LENGTH_SHORT).show();

                        // 重新加载作文列表
                        loadPreviousEssays();
                    }
                })
                .setNegativeButton("取消", null)
                .show();
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        essayDAO.close();  // 在活动销毁时关闭数据库连接
    }
}

