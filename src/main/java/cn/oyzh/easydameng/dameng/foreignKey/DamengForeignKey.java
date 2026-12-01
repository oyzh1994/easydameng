package cn.oyzh.easydameng.dameng.foreignKey;

import cn.oyzh.common.object.ObjectCopier;
import cn.oyzh.common.util.CollectionUtil;
import cn.oyzh.common.util.StringUtil;
import cn.oyzh.fx.db.DBForeignKey;
import cn.oyzh.fx.db.object.DBObject;
import javafx.beans.property.SimpleStringProperty;

import java.util.ArrayList;
import java.util.List;

/**
 * db表外键
 *
 * @author oyzh
 * @since 2024/01/25
 */
public class DamengForeignKey extends DBObject implements DBForeignKey, ObjectCopier<DamengForeignKey> {

    /**
     * 引用库名称
     */
    private SimpleStringProperty primaryKeyDatabaseProperty;

    /**
     * 引用表名称
     */
    private SimpleStringProperty primaryKeyTableProperty;

    /**
     * 引用字段列表
     */
    private List<String> primaryKeyColumns;

    /**
     * 获取引用库名称属性
     *
     * @return 引用库名称属性
     */
    public SimpleStringProperty primaryKeyDatabaseProperty() {
        if (this.primaryKeyDatabaseProperty == null) {
            this.primaryKeyDatabaseProperty = new SimpleStringProperty();
        }
        return this.primaryKeyDatabaseProperty;
    }

    /**
     * 获取引用表名称属性
     *
     * @return 引用表名称属性
     */
    public SimpleStringProperty primaryKeyTableProperty() {
        if (this.primaryKeyTableProperty == null) {
            this.primaryKeyTableProperty = new SimpleStringProperty();
        }
        return this.primaryKeyTableProperty;
    }

    /**
     * 设置引用库名称
     *
     * @param primaryKeyDatabase 引用库名称
     */
    public void setPrimaryKeyDatabase(String primaryKeyDatabase) {
        this.primaryKeyDatabaseProperty().set(primaryKeyDatabase);
        super.putOriginalData("primaryKeyDatabase", primaryKeyDatabase);
    }

    /**
     * 获取引用库名称
     *
     * @return 引用库名称
     */
    public String getPrimaryKeyDatabase() {
        String dbName = null;
        if (this.primaryKeyDatabaseProperty != null) {
            dbName = this.primaryKeyDatabaseProperty.get();
        }
        return dbName;
    }

    /**
     * 设置引用表名称
     *
     * @param primaryKeyTable 引用表名称
     */
    public void setPrimaryKeyTable(String primaryKeyTable) {
        this.primaryKeyTableProperty().set(primaryKeyTable);
        super.putOriginalData("primaryKeyTable", primaryKeyTable);
    }

    /**
     * 获取引用表名称
     *
     * @return 引用表名称
     */
    public String getPrimaryKeyTable() {
        if (this.primaryKeyTableProperty == null) {
            return null;
        }
        return this.primaryKeyTableProperty.get();
    }

    /**
     * 设置引用字段列表
     *
     * @param primaryKeyColumns 引用字段列表
     */
    public void setPrimaryKeyColumns(List<String> primaryKeyColumns) {
        this.primaryKeyColumns = primaryKeyColumns;
        super.putOriginalData("primaryKeyColumns", primaryKeyColumns);
    }

    /**
     * 添加引用字段
     *
     * @param columnName 字段名称
     */
    public void addPrimaryKeyColumn(String columnName) {
        if (this.primaryKeyColumns == null) {
            this.setPrimaryKeyColumns(new ArrayList<>());
        }
        this.primaryKeyColumns.add(columnName);
    }

    @Override
    public void copy(DamengForeignKey t1) {
        if (t1 != null) {
            this.copyForeignKey(t1);
            this.primaryKeyColumns = t1.primaryKeyColumns;
            this.setPrimaryKeyTable(t1.getPrimaryKeyTable());
            this.setPrimaryKeyDatabase(t1.getPrimaryKeyDatabase());
        }
    }

    /**
     * 获取引用字段列表
     */
    public List<String> getPrimaryKeyColumns() {
        return primaryKeyColumns;
    }
}
