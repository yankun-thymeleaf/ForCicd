package com.ilogst.HelloDemo.service;

import java.util.List;

import com.ilogst.HelloDemo.domain.MachineHis;
/**
 *  服务层
 * 
 * @author sbom
 */
public interface IHelloDemoService {

	/**
	 * 查询详细
	 * 
	 * @param  condition MachineHis
	 * @return 对象
	 */
	public List<MachineHis> selectTocHis(MachineHis condition);

}
