package sio.devoir2magazine.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sio.devoir2magazine.entities.Magazine;

import java.util.List;

@Repository
public interface MagazineRepository extends JpaRepository<Magazine, Integer>
{

//    @Query("SELECT m FROM Magazine m WHERE m.id = :id")
//    Magazine findById(@Param("id") Integer id);

    @Override
    List<Magazine> findAll();
}
