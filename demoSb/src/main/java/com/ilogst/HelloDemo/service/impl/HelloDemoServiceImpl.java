package com.ilogst.HelloDemo.service.impl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.stereotype.Service;

//import com.alibaba.druid.util.StringUtils;
import com.ilogst.HelloDemo.domain.MachineHis;
import com.ilogst.HelloDemo.mapper.HelloDemoMapper;
import com.ilogst.HelloDemo.service.IHelloDemoService;
import org.springframework.util.StringUtils;

/**
 * 服务层实现
 * 
 * @author sbom
 */
@EnableCaching
@Service("MachineHis")
public class HelloDemoServiceImpl implements IHelloDemoService {
	//@Autowired
	private HelloDemoMapper helloDemoMapper;

	/**
	 * 查询部件
	 * 
	 * @param condition MachineHis
	 * @return 信息
	 */
	@Override
	public List<MachineHis> selectTocHis(MachineHis condition) {

		// 标准参数
		Map<String, Object> params = condition.getParams();

		String beginTime = (String) params.get("beginTime");
		String endTime = (String) params.get("endTime");

		// 如果开始日期和结束日期都没有指定的时候，强行指定当前日期为止一个月的数据
		if (StringUtils.isEmpty(beginTime) && StringUtils.isEmpty(endTime)) {
			Calendar cl = Calendar.getInstance();

			SimpleDateFormat sf = new SimpleDateFormat("yyyy-MM-dd");

			endTime = sf.format(cl.getTime());

			// 当前日期的前一个月
			cl.setTime(new Date());
			cl.add(Calendar.MONTH, -1);
			cl.add(Calendar.DAY_OF_MONTH, +1);

			beginTime = sf.format(cl.getTime());

			System.out.print("beginTime:" + beginTime);
			System.out.print("endTime:" + endTime);
		}

		params.put("beginTime", beginTime);
		params.put("endTime", endTime);
		condition.setParams(params);

		return helloDemoMapper.selectTocHis(condition);
	}


}
