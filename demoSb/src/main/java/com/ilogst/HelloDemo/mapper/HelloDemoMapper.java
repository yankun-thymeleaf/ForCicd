package com.ilogst.HelloDemo.mapper;

import java.util.List;
import com.ilogst.HelloDemo.domain.MachineHis;

/**
 * 数据层
 * 
 * @author sbom
 */
public interface HelloDemoMapper {

	/**
	 * 查询信息
	 * 
	 * @param condition MachineHis
	 * @return 信息
	 */
	public List<MachineHis> selectTocHis(MachineHis condition);


}