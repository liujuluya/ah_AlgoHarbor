package com.ly.subject.common.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;
@Data
public class PageResult<T>  implements Serializable {

    private Integer pageNo = 1;

    private Integer pageSize = 20;

    private Integer total = 0;

    private Integer totalPage = 0;

    private List<T> pageList = Collections.emptyList();

    private Integer start = 1;

    private Integer end = 0;

    public Integer getPageNo() {
        return pageNo;
    }

    public void setPageNo(Integer pageNo) {
        if (pageNo == null || pageNo < 1) {
            this.pageNo = 1;
            return;
        }
        this.pageNo = pageNo;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        if (pageSize == null || pageSize < 1) {
            this.pageSize = 20;
            return;
        }
        this.pageSize = pageSize;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        if (total == null || total < 0) {
            this.total = 0;
        } else {
            this.total = total;
        }
        refreshPageInfo();
    }

    public Integer getTotalPage() {
        return totalPage;
    }

    public List<T> getPageList() {
        return pageList;
    }

    public void setPageList(List<T> pageList) {
        if (pageList == null) {
            this.pageList = Collections.emptyList();
            return;
        }
        this.pageList = pageList;
    }

    public void setRecords(List<T> result) {
        setPageList(result);
    }

    public Integer getStart() {
        return start;
    }

    public Integer getEnd() {
        return end;
    }

    private void refreshPageInfo() {
        if (this.pageSize != null && this.pageSize > 0) {
            this.totalPage = (this.total + this.pageSize - 1) / this.pageSize;
        } else {
            this.totalPage = 0;
        }
        this.start = (this.pageNo - 1) * this.pageSize + 1;
        this.end = Math.min(this.start + this.pageSize - 1, this.total);
        if (this.total == 0) {
            this.start = 0;
            this.end = 0;
        }
    }
}