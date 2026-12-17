package com.example.todoapp;

import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class TodoService {

    private final TodoMapper todoMapper;

    public TodoService(TodoMapper todoMapper) {
        this.todoMapper = todoMapper;
    }

    // 一覧・検索
    public List<Todo> search(String keyword, String category, String order) {
        return todoMapper.search(keyword, category, order);
    }

    // 1件取得
    public Todo findById(Long id) {
        return todoMapper.findById(id);
    }

    // 新規登録
    public void create(Todo todo) {
        todoMapper.insert(todo);
        log.info("登録 ID={}", todo.getId());
    }

    // 編集
    public void update(Todo todo) {
        todoMapper.update(todo);
        log.info("編集 ID={}", todo.getId());
    }

    // 削除
    public void delete(Long id) {
        todoMapper.deleteById(id);
        log.info("削除 ID={}", id);
    }
}
