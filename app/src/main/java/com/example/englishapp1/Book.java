package com.example.englishapp1;

    public class Book {
        private String title;
        private String author;
        private int coverImage; // 使用 int 类型存储 drawable 资源 ID
        private String htmlFile;

        public Book(String title, String author, int coverImage, String htmlFile) {
            this.title = title;
            this.author = author;
            this.coverImage = coverImage;
            this.htmlFile = htmlFile;
        }

        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }

        public int getCoverImage() {
            return coverImage;
        }

        public String getHtmlFile() {
            return htmlFile;
        }
    }
