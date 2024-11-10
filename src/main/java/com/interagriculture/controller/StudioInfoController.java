package com.interagriculture.controller;

import com.interagriculture.entity.StudioInfo;
import com.interagriculture.service.StudioInfoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * (StudioInfo)表控制层
 *
 * @author makejava
 * @since 2024-10-24 19:13:16
 */
@RestController
@RequestMapping("studioInfo")
public class StudioInfoController {
    /**
     * 服务对象
     */
    @Resource
    private StudioInfoService studioInfoService;

    /**
     * 分页查询
     *
     * @param studioInfo 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    @GetMapping
    public ResponseEntity<Page<StudioInfo>> queryByPage(StudioInfo studioInfo, PageRequest pageRequest) {
        return ResponseEntity.ok(this.studioInfoService.queryByPage(studioInfo, pageRequest));
    }

    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */
    @GetMapping("{id}")
    public ResponseEntity<StudioInfo> queryById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(this.studioInfoService.queryById(id));
    }

    /**
     * 新增数据
     *
     * @param studioInfo 实体
     * @return 新增结果
     */
    @PostMapping
    public ResponseEntity<StudioInfo> add(StudioInfo studioInfo) {
        return ResponseEntity.ok(this.studioInfoService.insert(studioInfo));
    }

    /**
     * 编辑数据
     *
     * @param studioInfo 实体
     * @return 编辑结果
     */
    @PutMapping
    public ResponseEntity<StudioInfo> edit(StudioInfo studioInfo) {
        return ResponseEntity.ok(this.studioInfoService.update(studioInfo));
    }

    /**
     * 删除数据
     *
     * @param id 主键
     * @return 删除是否成功
     */
    @DeleteMapping
    public ResponseEntity<Boolean> deleteById(Integer id) {
        return ResponseEntity.ok(this.studioInfoService.deleteById(id));
    }

}

