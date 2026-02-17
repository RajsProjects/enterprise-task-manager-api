package com.Enterprise_grade.demo.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.Enterprise_grade.demo.entity.Task;

public interface TaskRepository extends MongoRepository<Task, String> {
}
