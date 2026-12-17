package com.example.todoapp;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// @Controller … 「ブラウザからのアクセスを受け付ける係」という付箋
//   メソッドが return した文字（例："todos"）は templates/todos.html の画面を表示する、という意味
@Controller
public class HomeController {

    private final TodoService todoService;

    public HomeController(TodoService todoService) {
        this.todoService = todoService;
    }

    // @GetMapping("URL") … そのURLを「開いた」とき（GET）にこのメソッドを動かす
    //   リンクをクリックしたり、アドレスバーに入力したときがGET
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "やること管理いぇーい");
        return "index";
    }

    // 一覧画面
    @GetMapping("/todos")
    public String todos(
            // @RequestParam … URLの ? の後ろ（例：/todos?keyword=買い物）の値を受け取る
            // URLの ?keyword=○○ を受け取る。無くてもOK（無ければ null）
            @RequestParam(name = "keyword", required = false) String keyword,
            // URLの ?category=○○ を受け取る。無くてもOK（無ければ null）
            @RequestParam(name = "category", required = false) String category,
            // URLの ?order=○○ を受け取る。
            // defaultValue = "asc" … 指定が無いときは "asc" として扱う（＝デフォルト値）
            // 例）/todos            → order は "asc"  … 期限日が近い順（昇順）
            //     /todos?order=desc → order は "desc" … 期限日が遠い順（降順）
            // ※ 並べ替え本体は mapper/TodoMapper.xml の ORDER BY due_date
            @RequestParam(name = "order", defaultValue = "asc") String order,
            Model model) {

        // 念のためのチェック：「desc」以外の変な値（例：?order=abc）が来たら "asc" にそろえる
        order = "desc".equals(order) ? "desc" : "asc";

        model.addAttribute("todos", todoService.search(keyword, category, order));
        model.addAttribute("keyword", keyword);
        model.addAttribute("category", category);
        model.addAttribute("order", order);

        return "todos";
    }

    // 新規登録画面を開く
    @GetMapping("/todos/new")
    public String newTodo(Model model) {
        model.addAttribute("todo", new Todo());
        return "create";
    }

    // @PostMapping("URL") … フォームの送信ボタンが押されたとき（POST）にこのメソッドを動かす
    // @ModelAttribute … フォームに入力された値をまとめて Todo に詰めてくれる
    //   （name="title" の入力 → todo.title に入る）
    // @Valid … Todo.java に貼った @NotBlank などのルールでチェックする
    //   チェック結果は、すぐ後ろの BindingResult result に入る
    @PostMapping("/todos/confirm")
    public String confirm(@Valid @ModelAttribute Todo todo,
                          BindingResult result) {
        if (result.hasErrors()) {
            return "create";
        }
        return "create-confirm";
    }

    // 確認画面の「戻る」ボタン：入力した内容を持ったまま新規登録画面へ
    @PostMapping("/todos/new")
    public String back(@ModelAttribute Todo todo) {
        return "create";
    }

    // 確認画面の「登録」ボタン：DBに保存して一覧へ
    @PostMapping("/todos")
    public String create(@ModelAttribute Todo todo, RedirectAttributes redirectAttributes) {
        todoService.create(todo);
        redirectAttributes.addFlashAttribute("message", "登録しました");
        return "redirect:/todos";
    }

    // 編集画面を開く
    // @PathVariable("id") … URLの {id} の部分を受け取る
    //   例）/todos/5/edit → id に 5 が入る
    //   ※ @RequestParam は「?の後ろ」、@PathVariable は「URLの途中」
    @GetMapping("/todos/{id}/edit")
    public String edit(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        Todo todo = todoService.findById(id);
        if (todo == null) {
            redirectAttributes.addFlashAttribute("message", "見つかりませんでした");
            return "redirect:/todos";
        }
        model.addAttribute("todo", todo);
        return "edit";
    }

    // 編集の確認画面へ（@Valid で入力チェック。エラーなら編集画面に戻す）
    @PostMapping("/todos/{id}/confirm")
    public String editConfirm(@PathVariable("id") Long id,
                              @Valid @ModelAttribute Todo todo,
                              BindingResult result) {
        todo.setId(id);
        if (result.hasErrors()) {
            return "edit";
        }
        return "edit-confirm";
    }

    // 編集の確認画面の「戻る」ボタン
    @PostMapping("/todos/{id}/edit")
    public String editBack(@PathVariable("id") Long id, @ModelAttribute Todo todo) {
        todo.setId(id);
        return "edit";
    }

    // 編集の確認画面の「保存」ボタン：DBを更新して一覧へ
    @PostMapping("/todos/{id}")
    public String update(@PathVariable("id") Long id, @ModelAttribute Todo todo, RedirectAttributes redirectAttributes) {
        todo.setId(id);
        todoService.update(todo);
        redirectAttributes.addFlashAttribute("message", "保存しました");
        return "redirect:/todos";
    }

    // 削除の確認画面を開く
    @GetMapping("/todos/{id}/delete")
    public String deleteConfirm(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        Todo todo = todoService.findById(id);
        if (todo == null) {
            redirectAttributes.addFlashAttribute("message", "見つかりませんでした");
            return "redirect:/todos";
        }
        model.addAttribute("todo", todo);
        return "delete";
    }

    // 削除の確認画面の「削除」ボタン：DBから消して一覧へ
    @PostMapping("/todos/{id}/delete")
    public String delete(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        todoService.delete(id);
        redirectAttributes.addFlashAttribute("message", "削除しました");
        return "redirect:/todos";
    }
}
