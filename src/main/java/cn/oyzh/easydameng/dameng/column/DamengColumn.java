package cn.oyzh.easydameng.dameng.column;

import cn.oyzh.common.object.Destroyable;
import cn.oyzh.common.object.ObjectCopier;
import cn.oyzh.common.util.NumberUtil;
import cn.oyzh.common.util.RegexUtil;
import cn.oyzh.common.util.StringUtil;
import cn.oyzh.easydameng.util.DamengColumnUtil;
import cn.oyzh.fx.db.DBDialect;
import cn.oyzh.fx.db.column.DBColumn;
import cn.oyzh.fx.db.column.DBColumnFieldManager;
import cn.oyzh.fx.db.object.DBObject;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.util.Map;

/**
 * 达梦字段
 *
 * @author oyzh
 * @since 2023/12/20
 */
public class DamengColumn extends DBObject implements DBColumn, ObjectCopier<DamengColumn>, Destroyable {

    /**
     * 构造字段
     */
    public DamengColumn() {

    }

    /**
     * 构造字段
     *
     * @param name 字段名称
     */
    public DamengColumn(String name) {
        this.setName(name);
    }

    @Override
    public Object getDefaultValueFix() {
        Object defaultValue = this.getDefaultValue();
        if (defaultValue == null) {
            return null;
        }
        String valStr = defaultValue.toString();
        if (this.supportInteger()) {
            if (StringUtil.isBlank(valStr) || StringUtil.equalsIgnoreCase(valStr, "null")) {
                return null;
            }
            if (RegexUtil.isNumber(valStr)) {
                return NumberUtil.toLong(valStr);
            }
        }
        if (this.supportDigits()) {
            if (StringUtil.isBlank(valStr) || StringUtil.equalsIgnoreCase(valStr, "null")) {
                return null;
            }
            if (RegexUtil.isDecimal(valStr)) {
                return NumberUtil.toDouble(valStr);
            }
        }
        //        if (this.supportEnum()) {
        //            if (StringUtil.isBlank(valStr) || StringUtil.equalsIgnoreCase(valStr, "null")) {
        //                return null;
        //            }
        //        }
        return defaultValue;
    }

    @Override
    public DBDialect getDialect() {
        return DBDialect.DAMENG;
    }

    @Override
    public void copy(DamengColumn column) {
        if (column != null) {
            this.copyColumn(column);
        }
    }
}
