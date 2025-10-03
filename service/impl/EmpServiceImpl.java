package cn.kgc.service.impl;

import cn.kgc.entity.Emp;
import cn.kgc.mapper.EmpMapper;
import cn.kgc.service.EmpService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpServiceImpl extends ServiceImpl<EmpMapper,Emp> implements EmpService {

}
