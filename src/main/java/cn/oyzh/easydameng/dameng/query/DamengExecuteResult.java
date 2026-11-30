package cn.oyzh.easydameng.dameng.query;

import cn.oyzh.easydameng.dameng.DamengHelper;
import cn.oyzh.easydameng.dameng.column.DamengColumn;
import cn.oyzh.easydameng.dameng.record.DamengRecord;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 * 达梦执行结果
 *
 * @author oyzh
 * @since 2024/02/19
 */
public class DamengExecuteResult extends DamengQueryResult {

//    /**
//     * 是否全字段
//     */
//    private boolean fullColumn;

    @Override
    public void parseResult(ResultSet resultSet, Connection connection, boolean readonly) throws Exception {
        // 获取列数
        this.records = new ArrayList<>();
        this.columns = DamengHelper.parseColumns(resultSet);
        while (resultSet.next()) {
            DamengRecord record = new DamengRecord(this.getColumns(), readonly);
            int colIndex = 1;
            for (DamengColumn dbColumn : this.getColumns()) {
                Object data = resultSet.getObject(colIndex++);
//                // 获取几何值
//                if (dbColumn.supportGeometry()) {
//                    data = DamengHelper.getGeometryString(connection, data);
//                }
                record.putValue(dbColumn, data);
            }
            this.addRecord(record);
        }
    }

//    /** 设置是否全字段 */
//    public void setFullColumn(boolean fullColumn) {
//        this.fullColumn = fullColumn;
//    }
//
//    /** 是否全字段 */
//    public boolean isFullColumn() {
//        return fullColumn;
//    }
}
