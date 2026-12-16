package com.example.todoapp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

// @Data（Lombok）… getter / setter などを自動で作ってくれる付箋
//   これのおかげで getTitle() や setId() を自分で書かなくても使える
@Data
public class Todo {

    private Long id;

    // @NotBlank … 空欄・スペースだけの入力はダメ（文字の項目に使う）
    // @Size(max = 255) … 255文字まで
    // message = "…" … ルール違反のときに画面に出す文章
    // ※ チェックが動くのは Controller で @Valid を付けたときだけ
    @NotBlank(message = "やることを入力してください")
    @Size(max = 255, message = "やることは255文字以内で入力してください")
    private String title;

    // メモは空欄OK（@NotBlank が無い）。ただし255文字まで
    @Size(max = 255, message = "メモは255文字以内で入力してください")
    private String detail;

    // ジャンルは選ばないとダメ
    @NotBlank(message = "ジャンルを選んでください")
    private String category;

    // @NotNull … null（未選択）はダメ
    //   Integer（数字）には @NotBlank が使えないので、こちらを使う
    @NotNull(message = "優先度を選んでください")
    private Integer priority;

    // @DateTimeFormat … 画面から来た文字 "2026-12-16" を日付（LocalDate）に変換するときの形を指定
    //   yyyy=年4桁、MM=月2桁、dd=日2桁
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dueDate;

    private Boolean completed;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
