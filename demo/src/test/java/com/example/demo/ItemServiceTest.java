package com.example.demo;

import com.example.dto.StudentDto;
import com.example.Service.StudentService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@SpringBootTest
public class ItemServiceTest {

    @Autowired
    private StudentService StudentService;

    @Test
    void getAllTest(){

        List<StudentDto> itemDtos = StudentService.getAll();

        Assertions.assertNotNull(itemDtos);

        Assertions.assertNotEquals(0, itemDtos.size());

        for (int i = 0; i < itemDtos.size(); i++) {

            StudentDto itemDto = itemDtos.get(i);

            Assertions.assertNotNull(itemDto.getId());
            Assertions.assertNotNull(itemDto.getFirstNameStudent());
            Assertions.assertNotNull(itemDto.getLastNameStudent());
            Assertions.assertNotNull(itemDto.getAge());

        }

    }
    @Test
    void getByIdTest(){

        Random random = new Random();

        System.out.println(StudentService.getAll().size());

        int randomIndex = random.nextInt(StudentService.getAll().size());

        Long someIndex = StudentService.getAll().get(randomIndex).getId();

        StudentDto itemDto = StudentService.getById(someIndex);

        Assertions.assertNotNull(itemDto);

        Assertions.assertNotNull(itemDto.getId());
        Assertions.assertNotNull(itemDto.getFirstNameStudent());
        Assertions.assertNotNull(itemDto.getLastNameStudent());
        Assertions.assertNotNull(itemDto.getAge());

        StudentDto dto = StudentService.getById(-1L);
        Assertions.assertNull(dto);

    }

    @Test
    void addTest(){

        StudentDto item = new StudentDto();
        item.setFirstNameStudent("phone");
        item.setAge(20);

        StudentDto createdItem = StudentService.add(item);

        Assertions.assertNotNull(createdItem);

        Assertions.assertNotNull(createdItem.getId());
        Assertions.assertNotNull(createdItem.getAge());
        Assertions.assertNotNull(createdItem.getFirstNameStudent());
        Assertions.assertNotNull(createdItem.getLastNameStudent());

        Assertions.assertEquals(item.getFirstNameStudent(), createdItem.getFirstNameStudent());
        Assertions.assertEquals(item.getAge(), createdItem.getAge());

        StudentDto dto = StudentService.getById(createdItem.getId());

        Assertions.assertNotNull(dto);

        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getFirstNameStudent());
        Assertions.assertNotNull(dto.getLastNameStudent());
        Assertions.assertNotNull(dto.getAge());

        Assertions.assertEquals(createdItem.getId(), dto.getId());
        Assertions.assertEquals(createdItem.getFirstNameStudent(), dto.getFirstNameStudent());
        Assertions.assertEquals(createdItem.getLastNameStudent(), dto.getLastNameStudent());
        Assertions.assertEquals(createdItem.getAge(), dto.getAge());

    }

    @Test
    void updateTest(){

        Random random = new Random();

        int randomIndex = random.nextInt(StudentService.getAll().size());

        Long someIndex = StudentService.getAll().get(randomIndex).getId();

        StudentDto item = StudentDto
                .builder()
                .id(someIndex)
                .price(150000)
                .dtoName("laptop")
                .build();



        StudentDto updated = StudentService.update(item.getId(), item);

        Assertions.assertNotNull(updated);

        Assertions.assertNotNull(updated.getId());
        Assertions.assertNotNull(updated.getFirstNameStudent());
        Assertions.assertNotNull(updated.getLastNameStudent());
        Assertions.assertNotNull(updated.getAge());

        StudentDto changedItem = StudentService.getById(item.getId());

        Assertions.assertNotNull(changedItem);

        Assertions.assertNotNull(changedItem.getId());
        Assertions.assertNotNull(changedItem.getFirstNameStudent());
        Assertions.assertNotNull(changedItem.getLastNameStudent());
        Assertions.assertNotNull(changedItem.getAge());

        Assertions.assertEquals(updated.getId(), changedItem.getId());
        Assertions.assertEquals(updated.getFirstNameStudent(), changedItem.getFirstNameStudent());
        Assertions.assertEquals(updated.getLastNameStudent(), changedItem.getLastNameStudent());
        Assertions.assertEquals(updated.getAge(), changedItem.getAge());

    }

    @Test
    void deleteTest(){

        Random random = new Random();

        int randomIndex = random.nextInt(StudentService.getAll().size());

        Long someIndex = StudentService.getAll().get(randomIndex).getId();

        Assertions.assertTrue(StudentService.delete(someIndex));

        StudentDto itemDto = StudentService.getById(someIndex);

        Assertions.assertNull(itemDto);

    }

}
