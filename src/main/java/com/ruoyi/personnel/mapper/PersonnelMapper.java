
package com.ruoyi.personnel.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.personnel.entity.Personnel;
import com.ruoyi.personnel.entity.PersonnelQuery;
import org.apache.ibatis.annotations.Param;

public interface PersonnelMapper extends BaseMapper<Personnel> {

    IPage<Personnel> selectPersonnelList(Page<Personnel> page, @Param("query") PersonnelQuery query);
}
