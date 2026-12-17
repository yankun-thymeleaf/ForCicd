package com.ilogst.HelloDemo.service.impl;

import com.ilogst.HelloDemo.domain.MachineHis;
import com.ilogst.HelloDemo.mapper.HelloDemoMapper;
import com.ilogst.HelloDemo.service.IHelloDemoService;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

//import com.alibaba.druid.util.StringUtils;

/**
 * 服务层实现
 * 
 * @author sbom
 */
//@EnableCaching
@Service("machinehis")
public class HelloDemoServiceImpl implements IHelloDemoService {
	//@Autowired
	private HelloDemoMapper helloDemoMapper;

	private Connection conn;

	//private MysqlConnection mysqlConnection = new MysqlConnection();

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

//		// 如果开始日期和结束日期都没有指定的时候，强行指定当前日期为止一个月的数据
//		if (StringUtils.isEmpty(beginTime) && StringUtils.isEmpty(endTime)) {
//			Calendar cl = Calendar.getInstance();
//
//			SimpleDateFormat sf = new SimpleDateFormat("yyyy-MM-dd");
//
//			endTime = sf.format(cl.getTime());
//
//			// 当前日期的前一个月
//			cl.setTime(new Date());
//			cl.add(Calendar.MONTH, -1);
//			cl.add(Calendar.DAY_OF_MONTH, +1);
//
//			beginTime = sf.format(cl.getTime());
//
//			System.out.print("beginTime:" + beginTime);
//			System.out.print("endTime:" + endTime);
//		}
//
//		params.put("beginTime", beginTime);
//		params.put("endTime", endTime);
//		condition.setParams(params);

		//ysqlconnection mysqlConnection = new MysqlConnection();
		List<MachineHis> retList = new ArrayList<>();
		String column = condition.getColumn();
		String tableName = condition.getTableName();
		String sql = "SELECT " + column + " from " + tableName;

		System.out.println("sql:" + sql);

		try {
			conn = getConnect();
			//Statement stmt = conn.createStatement();
            ResultSet rs = conn.createStatement().executeQuery(sql);
			StringBuilder unames = new StringBuilder();

			while (rs.next()) {
				//return helloDemoMapper.selectTocHis(condition);
				unames.append(rs.getString("name")).append(", ");;
			}

			MachineHis machineHis = new MachineHis();
			machineHis.setColumn(unames.toString());
			retList.add(machineHis);

		} catch (SQLException e) {
			return retList;
        }

		return retList;
	}

	/**
	 *
	 * @return connection
	 * @throws SQLException exception
	 */
	public Connection getConnect() throws SQLException {
		String url = "jdbc:mysql://localhost:3306/mysql";
		String user = "root";
		String password = "123456";

		return DriverManager.getConnection(url, user, password);
	}
}
