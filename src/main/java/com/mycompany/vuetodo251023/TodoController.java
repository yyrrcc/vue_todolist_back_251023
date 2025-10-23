package com.mycompany.vuetodo251023;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
	
	// @autowired 사용하거나 final+생성자 이용
	private final TodoRepository todoRepository;
	public TodoController(TodoRepository todoRepository) {
		this.todoRepository = todoRepository;
	}
	
	// 모든 투두 리스트 조회
	@GetMapping
	public List<Todo> listTodos() {
		return todoRepository.findAll();
	}
	
	// 투두 추가
	@PostMapping
	public Todo createTodo(@RequestBody Todo todo) {
		return todoRepository.save(todo);
	}
	
	// 투두 삭제
	@DeleteMapping("/{id}")
	public void deleteTodoById(@PathVariable("id") Long id) {
		todoRepository.deleteById(id);
	}
	
	

}
