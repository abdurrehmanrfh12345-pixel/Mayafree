package defpackage;

import java.io.Serializable;
import java.math.BigInteger;

/* loaded from: classes2.dex */
public final class CA0 extends AbstractC8504xA0 {
    public final Serializable N;

    public CA0(Boolean bool) {
        bool.getClass();
        this.N = bool;
    }

    public static boolean m(CA0 ca0) {
        Serializable serializable = ca0.N;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // defpackage.AbstractC8504xA0
    public final AbstractC8504xA0 d() {
        return this;
    }

    @Override // defpackage.AbstractC8504xA0
    public final boolean e() {
        Serializable serializable = this.N;
        return serializable instanceof Boolean ? ((Boolean) serializable).booleanValue() : Boolean.parseBoolean(l());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CA0.class != obj.getClass()) {
            return false;
        }
        CA0 ca0 = (CA0) obj;
        Serializable serializable = this.N;
        Serializable serializable2 = ca0.N;
        if (serializable == null) {
            return serializable2 == null;
        }
        if (m(this) && m(ca0)) {
            return k().longValue() == ca0.k().longValue();
        }
        if (!(serializable instanceof Number) || !(serializable2 instanceof Number)) {
            return serializable.equals(serializable2);
        }
        double doubleValue = k().doubleValue();
        double doubleValue2 = ca0.k().doubleValue();
        if (doubleValue != doubleValue2) {
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
        return true;
    }

    @Override // defpackage.AbstractC8504xA0
    public final double f() {
        return this.N instanceof Number ? k().doubleValue() : Double.parseDouble(l());
    }

    public final int hashCode() {
        long doubleToLongBits;
        Serializable serializable = this.N;
        if (serializable == null) {
            return 31;
        }
        if (m(this)) {
            doubleToLongBits = k().longValue();
        } else {
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(k().doubleValue());
        }
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    @Override // defpackage.AbstractC8504xA0
    public final long j() {
        return this.N instanceof Number ? k().longValue() : Long.parseLong(l());
    }

    @Override // defpackage.AbstractC8504xA0
    public final Number k() {
        Serializable serializable = this.N;
        return serializable instanceof String ? new C5771mE0((String) serializable) : (Number) serializable;
    }

    @Override // defpackage.AbstractC8504xA0
    public final String l() {
        Serializable serializable = this.N;
        return serializable instanceof Number ? k().toString() : serializable instanceof Boolean ? ((Boolean) serializable).toString() : (String) serializable;
    }

    public CA0(Number number) {
        number.getClass();
        this.N = number;
    }

    public CA0(String str) {
        str.getClass();
        this.N = str;
    }
}
