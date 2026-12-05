package com.coosiks.mslift.repository;

import com.coosiks.mslift.entity.Exercise;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface ExerciseRepository extends JpaRepository<Exercise, UUID> {
}
