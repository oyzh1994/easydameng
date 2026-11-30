package cn.oyzh.easydameng.dameng.query;

import cn.oyzh.easydameng.dameng.column.DamengColumn;
import cn.oyzh.easydameng.dameng.column.DamengColumns;
import cn.oyzh.easydameng.dameng.record.DamengRecord;
import cn.oyzh.fx.db.query.DBQueryResult;

import java.util.Collections;
import java.util.List;

/**
 * 达梦查询结果抽象基类
 *
 * @author oyzh
 * @since 2024/08/19
 */
public abstract class DamengQueryResult extends DBQueryResult {

    @Override
    public DamengColumns getColumns() {
        return (DamengColumns) super.getColumns();
    }

    @Override
    public List<DamengRecord> getRecords() {
        return (List<DamengRecord>) super.getRecords();
    }
}
