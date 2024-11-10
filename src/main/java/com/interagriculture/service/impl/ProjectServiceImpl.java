package com.interagriculture.service.impl;

import com.interagriculture.entity.Project;
import com.interagriculture.mapper.ProjectMapper;
import com.interagriculture.service.ProjectService;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import javax.annotation.Resource;

/**
 * (Project)表服务实现类
 *
 * @author makejava
 * @since 2024-10-24 19:13:41
 */
@Service("projectService")
public class ProjectServiceImpl implements ProjectService {
    @Resource
    private ProjectMapper projectMapper;

    /**
     * 通过ID查询单条数据
     *
     * @param projectId 主键
     * @return 实例对象
     */
    @Override
    public Project queryById(Integer projectId) {
        return this.projectMapper.queryById(projectId);
    }

    /**
     * 分页查询
     *
     * @param project 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    @Override
    public Page<Project> queryByPage(Project project, PageRequest pageRequest) {
        long total = this.projectMapper.count(project);
        return new PageImpl<>(this.projectMapper.queryAllByLimit(project, pageRequest), pageRequest, total);
    }

    /**
     * 新增数据
     *
     * @param project 实例对象
     * @return 实例对象
     */
    @Override
    public Project insert(Project project) {
        this.projectMapper.insert(project);
        return project;
    }

    /**
     * 修改数据
     *
     * @param project 实例对象
     * @return 实例对象
     */
    @Override
    public Project update(Project project) {
        this.projectMapper.update(project);
        return this.queryById(project.getProjectId());
    }

    /**
     * 通过主键删除数据
     *
     * @param projectId 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Integer projectId) {
        return this.projectMapper.deleteById(projectId) > 0;
    }
}
