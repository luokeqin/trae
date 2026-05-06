
package com.ruoyi.personnel.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.personnel.entity.Personnel;
import com.ruoyi.personnel.entity.PersonnelQuery;

public interface IPersonnelService extends IService<Personnel> {

    IPage<Personnel> selectPersonnelPage(PersonnelQuery query);

    Personnel selectPersonnelById(Long id);

    boolean insertPersonnel(Personnel personnel);

    boolean updatePersonnel(Personnel personnel);

    boolean deletePersonnelById(Long id);

    boolean deletePersonnelByIds(Long[] ids);
}
