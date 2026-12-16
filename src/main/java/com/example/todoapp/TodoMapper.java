package com.example.todoapp;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

// @Mapper（MyBatis）… 「これはDBとやりとりする窓口です」という付箋
//   中身（SQL）は mapper/TodoMapper.xml に書いてあり、メソッド名でつながる
//   中身のクラスはMyBatisが自動で作るので、ここはメソッドの名前を並べるだけでいい
@Mapper
public interface TodoMapper {

    // @Param("keyword") … XMLの中で #{keyword} という名前で使えるようにする
    //   引数が2つ以上あるときは、どれがどの名前か分かるように付ける
    List<Todo> search(
        @Param("keyword") String keyword,
        @Param("category") String category,
        @Param("order") String order
    );

    void insert(Todo todo);

    Todo findById(Long id);

    void update(Todo todo);

    void deleteById(Long id);
}
