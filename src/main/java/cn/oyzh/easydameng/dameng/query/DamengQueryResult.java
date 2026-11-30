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

    /**
     * 字段列表
     */
    protected DamengColumns columns;

    /**
     * 行列表
     */
    protected List<DamengRecord> records;

}
