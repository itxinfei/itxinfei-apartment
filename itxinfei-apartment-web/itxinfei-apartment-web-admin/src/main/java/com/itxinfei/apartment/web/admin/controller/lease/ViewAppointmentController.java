package com.itxinfei.apartment.web.admin.controller.lease;


import com.itxinfei.apartment.common.result.Result;
import com.itxinfei.apartment.model.enums.AppointmentStatus;
import com.itxinfei.apartment.web.admin.service.ViewAppointmentService;
import com.itxinfei.apartment.web.admin.vo.appointment.AppointmentQueryVo;
import com.itxinfei.apartment.web.admin.vo.appointment.AppointmentVo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@Tag(name = "预约看房管理")
@RequestMapping("/admin/appointment")
@RestController
public class ViewAppointmentController {

    @Autowired
    ViewAppointmentService viewAppointmentService;

    @Operation(summary = "分页查询预约信息")
    @GetMapping("page")
    public Result<IPage<AppointmentVo>> page(@RequestParam long current, @RequestParam long size, AppointmentQueryVo queryVo) {
        Page<AppointmentVo> page = new Page<>(current,size);
        viewAppointmentService.customAppointmentPage(page,queryVo);
        return Result.ok(page);
    }

    @Operation(summary = "根据id更新预约状态")
    @PostMapping("updateStatusById")
    public Result updateStatusById(@RequestParam Long id, @RequestParam AppointmentStatus status) {
        return Result.ok();
    }

}
