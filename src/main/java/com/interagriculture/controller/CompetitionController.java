package com.interagriculture.controller;

import com.interagriculture.entity.Competition;
import com.interagriculture.service.CompetitionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * (Competition)表控制层
 *
 * @author makejava
 * @since 2024-10-24 19:14:15
 */
@RestController
@RequestMapping("competition")
public class CompetitionController {
    /**
     * 服务对象
     */
    @Resource
    private CompetitionService competitionService;

    /**
     * 分页查询
     *
     * @param competition 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    @GetMapping
    public ResponseEntity<Page<Competition>> queryByPage(Competition competition, PageRequest pageRequest) {
        return ResponseEntity.ok(this.competitionService.queryByPage(competition, pageRequest));
    }

    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */
    @GetMapping("{id}")
    public ResponseEntity<Competition> queryById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(this.competitionService.queryById(id));
    }

    /**
     * 新增数据
     *
     * @param competition 实体
     * @return 新增结果
     */
    @PostMapping
    public ResponseEntity<Competition> add(Competition competition) {
        return ResponseEntity.ok(this.competitionService.insert(competition));
    }

    /**
     * 编辑数据
     *
     * @param competition 实体
     * @return 编辑结果
     */
    @PutMapping
    public ResponseEntity<Competition> edit(Competition competition) {
        return ResponseEntity.ok(this.competitionService.update(competition));
    }

    /**
     * 删除数据
     *
     * @param id 主键
     * @return 删除是否成功
     */
    @DeleteMapping
    public ResponseEntity<Boolean> deleteById(Integer id) {
        return ResponseEntity.ok(this.competitionService.deleteById(id));
    }

}

