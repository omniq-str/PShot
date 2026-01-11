package e0;

import g0.C0219g;
import java.math.BigInteger;
import java.util.Objects;

/* loaded from: classes.dex */
public final class k extends AbstractC0206f {

    /* renamed from: a, reason: collision with root package name */
    private final Object f4778a;

    public k(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f4778a = bool;
    }

    private static boolean l(k kVar) {
        Object obj = kVar.f4778a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f4778a == null) {
            return kVar.f4778a == null;
        }
        if (l(this) && l(kVar)) {
            return i().longValue() == kVar.i().longValue();
        }
        Object obj2 = this.f4778a;
        if (!(obj2 instanceof Number) || !(kVar.f4778a instanceof Number)) {
            return obj2.equals(kVar.f4778a);
        }
        double dDoubleValue = i().doubleValue();
        double dDoubleValue2 = kVar.i().doubleValue();
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    public boolean h() {
        return k() ? ((Boolean) this.f4778a).booleanValue() : Boolean.parseBoolean(j());
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f4778a == null) {
            return 31;
        }
        if (l(this)) {
            jDoubleToLongBits = i().longValue();
        } else {
            Object obj = this.f4778a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(i().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    public Number i() {
        Object obj = this.f4778a;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new C0219g((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public String j() {
        Object obj = this.f4778a;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (m()) {
            return i().toString();
        }
        if (k()) {
            return ((Boolean) this.f4778a).toString();
        }
        throw new AssertionError("Unexpected value type: " + this.f4778a.getClass());
    }

    public boolean k() {
        return this.f4778a instanceof Boolean;
    }

    public boolean m() {
        return this.f4778a instanceof Number;
    }

    public boolean n() {
        return this.f4778a instanceof String;
    }

    public k(Number number) {
        Objects.requireNonNull(number);
        this.f4778a = number;
    }

    public k(String str) {
        Objects.requireNonNull(str);
        this.f4778a = str;
    }
}
