
package com.ruoyi.personnel.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonnelQuery {

    private String name;

    private String gender;

    private String department;

    private String status;

    private Integer pageNum = 1;

    private Integer pageSize = 10;
}
