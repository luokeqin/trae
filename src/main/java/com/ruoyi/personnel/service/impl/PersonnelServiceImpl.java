
package com.ruoyi.personnel.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.personnel.entity.Personnel;
import com.ruoyi.personnel.entity.PersonnelQuery;
import com.ruoyi.personnel.mapper.PersonnelMapper;
import com.ruoyi.personnel.service.IPersonnelService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
public class PersonnelServiceImpl extends ServiceImpl<PersonnelMapper, Personnel> implements IPersonnelService {

    @Override
    public IPage<Personnel> selectPersonnelPage(PersonnelQuery query) {
        Page<Personnel> page = new Page<>(query.getPageNum(), query.getPageSize());
        return baseMapper.selectPersonnelList(page, query);
    }

    @Override
    public Personnel selectPersonnelById(Long id) {
        return baseMapper.selectById(id);
    }

    @Override
    @Transactional
    public boolean insertPersonnel(Personnel personnel) {
        personnel.setCreateTime(new Date());
        personnel.setUpdateTime(new Date());
        return save(personnel);
    }

    @Override
    @Transactional
    public boolean updatePersonnel(Personnel personnel) {
        personnel.setUpdateTime(new Date());
        return updateById(personnel);
    }

    @Override
    @Transactional
    public boolean deletePersonnelById(Long id) {
        return removeById(id);
    }

    @Override
    @Transactional
    public boolean deletePersonnelByIds(Long[] ids) {
        return removeByIds(java.util.Arrays.asList(ids));
    }
}
