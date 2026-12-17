package com.ilogst.HelloDemo.domain;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 履历list
 * 
 * @author sbom
 */
public class MachineHis {
	
	private static final long serialVersionUID = 1L;
	
    /**
     * 一级部位(检索条件)
     */
	private String tocPackageNo;
	
    /** 请求参数 */
    private Map<String, Object> params;

    public String getColumn() {
        return column;
    }

    public void setColumn(String column) {
        this.column = column;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    private String column;

	private String tableName;


	/**
	 * @return tocPackageNo
	 */
	public String getTocPackageNo() {
		return tocPackageNo;
	}

	/**
	 * @param tocPackageNo 要设置的 tocPackageNo
	 */
	public void setTocPackageNo(String tocPackageNo) {
		this.tocPackageNo = tocPackageNo;
	}

	public Map<String, Object> getParams()
    {
        if (params == null)
        {
            params = new HashMap<String, Object>();
        }
        return params;
    }

    public void setParams(Map<String, Object> params)
    {
        this.params = params;
    }
}
