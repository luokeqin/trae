
package com.ruoyi.personnel.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ruoyi.personnel.entity.Personnel;
import com.ruoyi.personnel.entity.PersonnelQuery;
import com.ruoyi.personnel.service.IPersonnelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/personnel")
@CrossOrigin(origins = "*")
public class PersonnelController {

    @Autowired
    private IPersonnelService personnelService;

    @GetMapping("/list")
    public ResponseEntity<Map<String, Object>> list(PersonnelQuery query) {
        IPage<Personnel> page = personnelService.selectPersonnelPage(query);
        Map<String, Object> result = new HashMap<>();
        result.put("total", page.getTotal());
        result.put("rows", page.getRecords());
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Personnel> getInfo(@PathVariable Long id) {
        Personnel personnel = personnelService.selectPersonnelById(id);
        return ResponseEntity.ok(personnel);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> add(@RequestBody Personnel personnel) {
        Map<String, Object> result = new HashMap<>();
        boolean success = personnelService.insertPersonnel(personnel);
        result.put("success", success);
        result.put("message", success ? "添加成功" : "添加失败");
        return ResponseEntity.ok(result);
    }

    @PutMapping
    public ResponseEntity<Map<String, Object>> edit(@RequestBody Personnel personnel) {
        Map<String, Object> result = new HashMap<>();
        boolean success = personnelService.updatePersonnel(personnel);
        result.put("success", success);
        result.put("message", success ? "修改成功" : "修改失败");
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> remove(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        boolean success = personnelService.deletePersonnelById(id);
        result.put("success", success);
        result.put("message", success ? "删除成功" : "删除失败");
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/batch")
    public ResponseEntity<Map<String, Object>> batchRemove(@RequestBody Long[] ids) {
        Map<String, Object> result = new HashMap<>();
        boolean success = personnelService.deletePersonnelByIds(ids);
        result.put("success", success);
        result.put("message", success ? "批量删除成功" : "批量删除失败");
        return ResponseEntity.ok(result);
    }
}
