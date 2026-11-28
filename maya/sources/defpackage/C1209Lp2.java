package defpackage;

import com.google.crypto.tink.subtle.Base64;
import java.io.Serializable;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* renamed from: Lp2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1209Lp2 extends AbstractC1105Kp2 {
    public final /* synthetic */ int a;

    public /* synthetic */ C1209Lp2(int i) {
        this.a = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00dd, code lost:
    
        if (r10.R() != 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e0, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00e1, code lost:
    
        r1 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00eb, code lost:
    
        if (java.lang.Integer.parseInt(r1) != 0) goto L59;
     */
    @Override // defpackage.AbstractC1105Kp2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object read(DA0 da0) {
        boolean z;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList();
                da0.c();
                while (da0.G()) {
                    try {
                        arrayList.add(Integer.valueOf(da0.R()));
                    } catch (NumberFormatException e) {
                        throw new RuntimeException(e);
                    }
                }
                da0.w();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i = 0; i < size; i++) {
                    atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
                }
                return atomicIntegerArray;
            case 1:
                if (da0.s0() == EA0.V) {
                    da0.c0();
                    return null;
                }
                String g0 = da0.g0();
                if (g0.length() == 1) {
                    return Character.valueOf(g0.charAt(0));
                }
                throw new RuntimeException("Expecting character, got: ".concat(g0));
            case 2:
                EA0 s0 = da0.s0();
                if (s0 == EA0.V) {
                    da0.c0();
                    return null;
                }
                if (s0 == EA0.U) {
                    return Boolean.toString(da0.P());
                }
                return da0.g0();
            case 3:
                if (da0.s0() == EA0.V) {
                    da0.c0();
                    return null;
                }
                return new StringBuilder(da0.g0());
            case 4:
                if (da0.s0() == EA0.V) {
                    da0.c0();
                    return null;
                }
                return new StringBuffer(da0.g0());
            case 5:
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            case 6:
                if (da0.s0() == EA0.V) {
                    da0.c0();
                    return null;
                }
                String g02 = da0.g0();
                if ("null".equals(g02)) {
                    return null;
                }
                return new URL(g02);
            case 7:
                if (da0.s0() == EA0.V) {
                    da0.c0();
                    return null;
                }
                try {
                    String g03 = da0.g0();
                    if ("null".equals(g03)) {
                        return null;
                    }
                    return new URI(g03);
                } catch (URISyntaxException e2) {
                    throw new RuntimeException(e2);
                }
            case 8:
                if (da0.s0() == EA0.V) {
                    da0.c0();
                    return null;
                }
                return InetAddress.getByName(da0.g0());
            case 9:
                if (da0.s0() == EA0.V) {
                    da0.c0();
                    return null;
                }
                return UUID.fromString(da0.g0());
            case 10:
                return Currency.getInstance(da0.g0());
            case 11:
                if (da0.s0() == EA0.V) {
                    da0.c0();
                    return null;
                }
                da0.d();
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (da0.s0() != EA0.Q) {
                    String V = da0.V();
                    int R = da0.R();
                    if ("year".equals(V)) {
                        i2 = R;
                    } else if ("month".equals(V)) {
                        i3 = R;
                    } else if ("dayOfMonth".equals(V)) {
                        i4 = R;
                    } else if ("hourOfDay".equals(V)) {
                        i5 = R;
                    } else if ("minute".equals(V)) {
                        i6 = R;
                    } else if ("second".equals(V)) {
                        i7 = R;
                    }
                }
                da0.y();
                return new GregorianCalendar(i2, i3, i4, i5, i6, i7);
            case 12:
                if (da0.s0() == EA0.V) {
                    da0.c0();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(da0.g0(), "_");
                String nextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String nextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String nextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                if (nextToken2 == null && nextToken3 == null) {
                    return new Locale(nextToken);
                }
                if (nextToken3 == null) {
                    return new Locale(nextToken, nextToken2);
                }
                return new Locale(nextToken, nextToken2, nextToken3);
            case TYPE_UINT32_VALUE:
                return read(da0);
            case TYPE_ENUM_VALUE:
                BitSet bitSet = new BitSet();
                da0.c();
                EA0 s02 = da0.s0();
                int i8 = 0;
                while (s02 != EA0.O) {
                    int ordinal = s02.ordinal();
                    boolean z2 = true;
                    if (ordinal == 5) {
                        String g04 = da0.g0();
                        try {
                            break;
                        } catch (NumberFormatException unused) {
                            throw new RuntimeException(AbstractC5894mj.s("Error: Expecting: bitset number value (1, 0), Found: ", g04));
                        }
                    } else if (ordinal == 6) {
                        break;
                    } else if (ordinal == 7) {
                        z = da0.P();
                    } else {
                        throw new RuntimeException("Invalid bitset value type: " + s02);
                    }
                    if (z) {
                        bitSet.set(i8);
                    }
                    i8++;
                    s02 = da0.s0();
                }
                da0.w();
                return bitSet;
            case 15:
                EA0 s03 = da0.s0();
                if (s03 == EA0.V) {
                    da0.c0();
                    return null;
                }
                if (s03 == EA0.S) {
                    return Boolean.valueOf(Boolean.parseBoolean(da0.g0()));
                }
                return Boolean.valueOf(da0.P());
            case 16:
                if (da0.s0() == EA0.V) {
                    da0.c0();
                    return null;
                }
                try {
                    return Byte.valueOf((byte) da0.R());
                } catch (NumberFormatException e3) {
                    throw new RuntimeException(e3);
                }
            case TYPE_SINT32_VALUE:
                if (da0.s0() == EA0.V) {
                    da0.c0();
                    return null;
                }
                try {
                    return Short.valueOf((short) da0.R());
                } catch (NumberFormatException e4) {
                    throw new RuntimeException(e4);
                }
            case TYPE_SINT64_VALUE:
                if (da0.s0() == EA0.V) {
                    da0.c0();
                    return null;
                }
                try {
                    return Integer.valueOf(da0.R());
                } catch (NumberFormatException e5) {
                    throw new RuntimeException(e5);
                }
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                try {
                    return new AtomicInteger(da0.R());
                } catch (NumberFormatException e6) {
                    throw new RuntimeException(e6);
                }
            default:
                return new AtomicBoolean(da0.P());
        }
    }

    public void write(KA0 ka0, AbstractC8504xA0 abstractC8504xA0) {
        if (abstractC8504xA0 != null && !(abstractC8504xA0 instanceof C9004zA0)) {
            if (abstractC8504xA0 instanceof CA0) {
                CA0 i = abstractC8504xA0.i();
                Serializable serializable = i.N;
                if (serializable instanceof Number) {
                    ka0.R(i.k());
                    return;
                } else if (serializable instanceof Boolean) {
                    ka0.W(i.e());
                    return;
                } else {
                    ka0.V(i.l());
                    return;
                }
            }
            if (abstractC8504xA0 instanceof C7254sA0) {
                ka0.d();
                Iterator it = abstractC8504xA0.g().N.iterator();
                while (it.hasNext()) {
                    write(ka0, (AbstractC8504xA0) it.next());
                }
                ka0.w();
                return;
            }
            if (abstractC8504xA0 instanceof AA0) {
                ka0.g();
                Iterator it2 = ((C3537dJ0) abstractC8504xA0.h().N.entrySet()).iterator();
                while (((C3286cJ0) it2).hasNext()) {
                    C3787eJ0 b = ((C3286cJ0) it2).b();
                    ka0.z((String) b.getKey());
                    write(ka0, (AbstractC8504xA0) b.getValue());
                }
                ka0.y();
                return;
            }
            throw new IllegalArgumentException("Couldn't write " + abstractC8504xA0.getClass());
        }
        ka0.D();
    }

    @Override // defpackage.AbstractC1105Kp2
    public final void write(KA0 ka0, Object obj) {
        switch (this.a) {
            case 0:
                ka0.d();
                int length = ((AtomicIntegerArray) obj).length();
                for (int i = 0; i < length; i++) {
                    ka0.J(r6.get(i));
                }
                ka0.w();
                return;
            case 1:
                Character ch = (Character) obj;
                ka0.V(ch == null ? null : String.valueOf(ch));
                return;
            case 2:
                ka0.V((String) obj);
                return;
            case 3:
                StringBuilder sb = (StringBuilder) obj;
                ka0.V(sb == null ? null : sb.toString());
                return;
            case 4:
                StringBuffer stringBuffer = (StringBuffer) obj;
                ka0.V(stringBuffer == null ? null : stringBuffer.toString());
                return;
            case 5:
                throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + ((Class) obj).getName() + ". Forgot to register a type adapter?");
            case 6:
                URL url = (URL) obj;
                ka0.V(url == null ? null : url.toExternalForm());
                return;
            case 7:
                URI uri = (URI) obj;
                ka0.V(uri == null ? null : uri.toASCIIString());
                return;
            case 8:
                InetAddress inetAddress = (InetAddress) obj;
                ka0.V(inetAddress == null ? null : inetAddress.getHostAddress());
                return;
            case 9:
                UUID uuid = (UUID) obj;
                ka0.V(uuid == null ? null : uuid.toString());
                return;
            case 10:
                ka0.V(((Currency) obj).getCurrencyCode());
                return;
            case 11:
                if (((Calendar) obj) == null) {
                    ka0.D();
                    return;
                }
                ka0.g();
                ka0.z("year");
                ka0.J(r6.get(1));
                ka0.z("month");
                ka0.J(r6.get(2));
                ka0.z("dayOfMonth");
                ka0.J(r6.get(5));
                ka0.z("hourOfDay");
                ka0.J(r6.get(11));
                ka0.z("minute");
                ka0.J(r6.get(12));
                ka0.z("second");
                ka0.J(r6.get(13));
                ka0.y();
                return;
            case 12:
                Locale locale = (Locale) obj;
                ka0.V(locale == null ? null : locale.toString());
                return;
            case TYPE_UINT32_VALUE:
                write(ka0, (AbstractC8504xA0) obj);
                return;
            case TYPE_ENUM_VALUE:
                BitSet bitSet = (BitSet) obj;
                ka0.d();
                int length2 = bitSet.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    ka0.J(bitSet.get(i2) ? 1L : 0L);
                }
                ka0.w();
                return;
            case 15:
                ka0.P((Boolean) obj);
                return;
            case 16:
                ka0.R((Number) obj);
                return;
            case TYPE_SINT32_VALUE:
                ka0.R((Number) obj);
                return;
            case TYPE_SINT64_VALUE:
                ka0.R((Number) obj);
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ka0.J(((AtomicInteger) obj).get());
                return;
            default:
                ka0.W(((AtomicBoolean) obj).get());
                return;
        }
    }

    @Override // defpackage.AbstractC1105Kp2
    public AbstractC8504xA0 read(DA0 da0) {
        if (da0 instanceof GA0) {
            GA0 ga0 = (GA0) da0;
            EA0 s0 = ga0.s0();
            EA0 ea0 = EA0.R;
            if (s0 != ea0 && s0 != EA0.O && s0 != EA0.Q && s0 != EA0.W) {
                AbstractC8504xA0 abstractC8504xA0 = (AbstractC8504xA0) ga0.y0();
                if (ga0.s0() == ea0) {
                    ga0.V();
                    ga0.e0[ga0.d0 - 2] = "null";
                } else {
                    ga0.z0();
                    int i = ga0.d0;
                    if (i > 0) {
                        ga0.e0[i - 1] = "null";
                    }
                }
                int i2 = ga0.d0;
                if (i2 > 0) {
                    int[] iArr = ga0.f0;
                    int i3 = i2 - 1;
                    iArr[i3] = iArr[i3] + 1;
                }
                return abstractC8504xA0;
            }
            throw new IllegalStateException("Unexpected " + s0 + " when reading a JsonElement.");
        }
        int ordinal = da0.s0().ordinal();
        if (ordinal == 0) {
            C7254sA0 c7254sA0 = new C7254sA0();
            da0.c();
            while (da0.G()) {
                c7254sA0.m(read(da0));
            }
            da0.w();
            return c7254sA0;
        }
        if (ordinal == 2) {
            AA0 aa0 = new AA0();
            da0.d();
            while (da0.G()) {
                aa0.m(da0.V(), read(da0));
            }
            da0.y();
            return aa0;
        }
        if (ordinal == 5) {
            return new CA0(da0.g0());
        }
        if (ordinal == 6) {
            return new CA0(new C5771mE0(da0.g0()));
        }
        if (ordinal == 7) {
            return new CA0(Boolean.valueOf(da0.P()));
        }
        if (ordinal == 8) {
            da0.c0();
            return C9004zA0.N;
        }
        throw new IllegalArgumentException();
    }
}
