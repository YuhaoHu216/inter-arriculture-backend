package com.interagriculture.controller;

import com.interagriculture.entity.Data;
import com.interagriculture.service.DataService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * (Data)表控制层
 *
 * @author makejava
 * @since 2024-10-24 19:14:05
 */
@RestController
@RequestMapping("data")
public class DataController {
    /**
     * 服务对象
     */
    @Resource
    private DataService dataService;

    /**
     * 分页查询
     *
     * @param data 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    @GetMapping
    public ResponseEntity<Page<Data>> queryByPage(Data data, PageRequest pageRequest) {
        return ResponseEntity.ok(this.dataService.queryByPage(data, pageRequest));
    }

    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */
    @GetMapping("{id}")
    public ResponseEntity<Data> queryById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(this.dataService.queryById(id));
    }

    /**
     * 新增数据
     *
     * @param data 实体
     * @return 新增结果
     */
    @PostMapping
    public ResponseEntity<Data> add(Data data) {
        return ResponseEntity.ok(this.dataService.insert(data));
    }

    /**
     * 编辑数据
     *
     * @param data 实体
     * @return 编辑结果
     */
    @PutMapping
    public ResponseEntity<Data> edit(Data data) {
        return ResponseEntity.ok(this.dataService.update(data));
    }

    /**
     * 删除数据
     *
     * @param id 主键
     * @return 删除是否成功
     */
    @DeleteMapping
    public ResponseEntity<Boolean> deleteById(Integer id) {
        return ResponseEntity.ok(this.dataService.deleteById(id));
    }

}

