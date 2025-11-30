package com.example.demo;

import com.example.Mapper.StudentMapper;
import com.example.dto.StudentDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class ItemMapperTest {

    @Autowired
    private StudentMapper StudentMapper;

    @Test
    void convertEntityToDtoTest(){

        Student StudentEntity = new Student(1L, "Rustam", "Serikzhan", 20);

        StudentDto dtoItem = StudentMapper.toDto(entityItem);

        Assertions.assertNotNull(dtoItem);

        Assertions.assertNotNull(dtoItem.getId());
        Assertions.assertNotNull(dtoItem.getDtoName());
        Assertions.assertNotNull(dtoItem.getPrice());

        Assertions.assertEquals(entityItem.getId(), dtoItem.getId());
        Assertions.assertEquals(entityItem.getName(), dtoItem.getDtoName());
        Assertions.assertEquals(entityItem.getPrice(), dtoItem.getPrice());

    }

    @Test
    void convertDtoToEntityTest(){

        ItemDto dtoItem = ItemDto
                .builder()
                .id(1L)
                .dtoName("phone")
                .price(200000)
                .build();

        Item entityItem = itemMapper.toEntity(dtoItem);

        Assertions.assertNotNull(entityItem);

        Assertions.assertNotNull(entityItem.getId());
        Assertions.assertNotNull(entityItem.getName());
        Assertions.assertNotNull(entityItem.getPrice());

        Assertions.assertEquals(dtoItem.getId(), entityItem.getId());
        Assertions.assertEquals(dtoItem.getDtoName(), entityItem.getName());
        Assertions.assertEquals(dtoItem.getPrice(), entityItem.getPrice());

    }

    @Test
    void convertEntityListToDtoList(){

        List<Item> entityList = new ArrayList<>();

        entityList.add(new Item(1L, "phone", 200000));
        entityList.add(new Item(2L, "laptop", 300000));
        entityList.add(new Item(3L, "tv", 100000));

        List<ItemDto> dtoList = itemMapper.toDtoList(entityList);

        // 1
        Assertions.assertNotNull(dtoList);

        // 2
        Assertions.assertNotEquals(0, dtoList.size());

        // 3
        Assertions.assertEquals(entityList.size(), dtoList.size());

        // 4
        for (int i = 0; i < entityList.size(); i++) {

            Item entityItem = entityList.get(i);
            ItemDto dtoItem = itemMapper.toDto(entityItem);

            Assertions.assertNotNull(dtoItem);

            Assertions.assertNotNull(dtoItem.getId());
            Assertions.assertNotNull(dtoItem.getDtoName());
            Assertions.assertNotNull(dtoItem.getPrice());

            Assertions.assertEquals(entityItem.getId(), dtoItem.getId());
            Assertions.assertEquals(entityItem.getName(), dtoItem.getDtoName());
            Assertions.assertEquals(entityItem.getPrice(), dtoItem.getPrice());

        }

    }

}