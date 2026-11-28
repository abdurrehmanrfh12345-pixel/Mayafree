package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class LL0 implements InterfaceC6659pm2 {
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public final Context a;
    public final List b = TK.m("get_location", "navigate_to", "search_nearby", "show_on_map");

    public LL0(Context context) {
        this.a = context;
    }

    public static Location g(LL0 ll0) {
        Object obj;
        SharedPreferences sharedPreferences;
        long j;
        ll0.getClass();
        try {
            sharedPreferences = ll0.a.getSharedPreferences("maya_location", 0);
            j = sharedPreferences.getLong("fix_ts", 0L);
        } catch (Throwable th) {
            obj = new RK1(th);
        }
        if (j > 0 && System.currentTimeMillis() - j <= 86400000 && sharedPreferences.contains("fix_lat") && sharedPreferences.contains("fix_lon")) {
            Location location = new Location("cached");
            location.setLatitude(sharedPreferences.getFloat("fix_lat", 0.0f));
            location.setLongitude(sharedPreferences.getFloat("fix_lon", 0.0f));
            location.setTime(j);
            obj = location;
            return (Location) (obj instanceof RK1 ? null : obj);
        }
        return null;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("get_location"), C0573Fm2.a("navigate_to"), C0573Fm2.a("search_nearby"), C0573Fm2.a("show_on_map"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0016. Please report as an issue. */
    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        JSONObject s;
        JSONObject jSONObject2;
        int hashCode = str.hashCode();
        Context context = this.a;
        switch (hashCode) {
            case -22011266:
                if (str.equals("get_location")) {
                    return i(cs);
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case 419370622:
                if (str.equals("show_on_map")) {
                    String string = jSONObject.getString("place");
                    try {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=" + Uri.encode(string))).addFlags(268435456));
                        jSONObject2 = new JSONObject();
                        jSONObject2.put("success", true);
                        jSONObject2.put("message", "'" + string + "' map pe dikha diya 🗺️");
                        return jSONObject2;
                    } catch (Exception unused) {
                        s = AbstractC8195vw.s("success", "message", "Map app nahi mila.", false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                            s.put("_reason", "not_found");
                        }
                        return s;
                    }
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case 1310823670:
                if (str.equals("search_nearby")) {
                    String string2 = jSONObject.getString("query");
                    try {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=" + Uri.encode(string2))).addFlags(268435456));
                        jSONObject2 = new JSONObject();
                        jSONObject2.put("success", true);
                        jSONObject2.put("message", "Aas-paas '" + string2 + "' dhoondh raha map khol diya.");
                        return jSONObject2;
                    } catch (Exception unused2) {
                        s = AbstractC8195vw.s("success", "message", "Map app nahi mila.", false);
                        return s;
                    }
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case 1907960841:
                if (str.equals("navigate_to")) {
                    String string3 = jSONObject.getString("destination");
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("google.navigation:q=" + Uri.encode(string3)));
                    intent.setPackage("com.google.android.apps.maps");
                    intent.addFlags(268435456);
                    try {
                        context.startActivity(intent);
                        String concat = string3.concat(" ke liye navigation chalu kar diya 🧭");
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("success", true);
                        jSONObject3.put("message", concat);
                        return jSONObject3;
                    } catch (Exception unused3) {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=" + Uri.encode(string3))).addFlags(268435456));
                        return AbstractC8195vw.s("success", "message", "Map khol diya " + string3 + " ke liye.", true);
                    }
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            default:
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
        }
    }

    public final String d() {
        Location k = k();
        if (k == null) {
            return null;
        }
        m(k);
        String n = n(k);
        if (n == null) {
            return null;
        }
        l(n);
        return n;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(long j, CS cs) {
        CL0 cl0;
        int i;
        C1727Qp1 c1727Qp1;
        String str;
        if (cs instanceof CL0) {
            cl0 = (CL0) cs;
            int i2 = cl0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cl0.T = i2 - Integer.MIN_VALUE;
                Object obj = cl0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = cl0.T;
                if (i != 0) {
                    LX2.c(obj);
                    C1727Qp1 f = f();
                    if (f != null && ((Number) f.O).longValue() >= System.currentTimeMillis() - 1800000) {
                        return f.N;
                    }
                    if (!j()) {
                        if (f != null) {
                            return (String) f.N;
                        }
                        return null;
                    }
                    if (!c.compareAndSet(false, true)) {
                        if (f != null) {
                            return (String) f.N;
                        }
                        return null;
                    }
                    try {
                        EL0 el0 = new EL0(this, null);
                        cl0.Q = f;
                        cl0.T = 1;
                        Object e = AbstractC6067nP2.e(j, el0, cl0);
                        if (e == enumC7579tT) {
                            return enumC7579tT;
                        }
                        obj = e;
                        c1727Qp1 = f;
                    } catch (Exception unused) {
                        c1727Qp1 = f;
                        if (c1727Qp1 == null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c1727Qp1 = cl0.Q;
                    try {
                        LX2.c(obj);
                    } catch (Exception unused2) {
                        if (c1727Qp1 == null) {
                            return (String) c1727Qp1.N;
                        }
                        return null;
                    }
                }
                str = (String) obj;
                if (str == null) {
                    return str;
                }
                if (c1727Qp1 != null) {
                    return (String) c1727Qp1.N;
                }
                return null;
            }
        }
        cl0 = new CL0(this, cs);
        Object obj2 = cl0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = cl0.T;
        if (i != 0) {
        }
        str = (String) obj2;
        if (str == null) {
        }
    }

    public final C1727Qp1 f() {
        Object rk1;
        SharedPreferences sharedPreferences;
        String string;
        try {
            sharedPreferences = this.a.getSharedPreferences("maya_location", 0);
            string = sharedPreferences.getString("area", null);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (string != null) {
            if (!(!AbstractC2396Xa2.p(string))) {
                string = null;
            }
            if (string != null) {
                rk1 = new C1727Qp1(string, Long.valueOf(sharedPreferences.getLong("area_ts", 0L)));
                return (C1727Qp1) (rk1 instanceof RK1 ? null : rk1);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(long j, CS cs) {
        FL0 fl0;
        int i;
        Object obj;
        Object rk1;
        try {
            if (cs instanceof FL0) {
                fl0 = (FL0) cs;
                int i2 = fl0.S;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    fl0.S = i2 - Integer.MIN_VALUE;
                    Object obj2 = fl0.Q;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = fl0.S;
                    if (i != 0) {
                        LX2.c(obj2);
                        Location k = k();
                        if (k != null) {
                            m(k);
                            return k;
                        }
                        if (!j()) {
                            return null;
                        }
                        LocationManager locationManager = (LocationManager) this.a.getSystemService("location");
                        Iterator it = TK.m("network", "gps").iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it.next();
                            try {
                                rk1 = Boolean.valueOf(locationManager.isProviderEnabled((String) obj));
                            } catch (Throwable th) {
                                rk1 = new RK1(th);
                            }
                            Object obj3 = Boolean.FALSE;
                            if (rk1 instanceof RK1) {
                                rk1 = obj3;
                            }
                            if (((Boolean) rk1).booleanValue()) {
                                break;
                            }
                        }
                        String str = (String) obj;
                        if (str == null) {
                            return null;
                        }
                        HL0 hl0 = new HL0(locationManager, str, this, null);
                        fl0.S = 1;
                        obj2 = AbstractC6067nP2.e(j, hl0, fl0);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj2);
                    }
                    return (Location) obj2;
                }
            }
            if (i != 0) {
            }
            return (Location) obj2;
        } catch (SecurityException unused) {
            return null;
        }
        fl0 = new FL0(this, cs);
        Object obj22 = fl0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = fl0.S;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(CS cs) {
        IL0 il0;
        int i;
        LL0 ll0;
        Location g;
        Location location;
        Location location2;
        LL0 ll02;
        JSONObject s;
        Object rk1;
        String str;
        if (cs instanceof IL0) {
            il0 = (IL0) cs;
            int i2 = il0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                il0.V = i2 - Integer.MIN_VALUE;
                Object obj = il0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = il0.V;
                String str2 = null;
                if (i != 0) {
                    LX2.c(obj);
                    if (!j()) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Location permission OFF hai — Permissions screen se 'Location' allow karo.", false);
                        if (!AbstractC2396Xa2.p("needs_permission")) {
                            s2.put("_reason", "needs_permission");
                        }
                        return s2;
                    }
                    il0.Q = this;
                    il0.V = 1;
                    obj = h(6000L, il0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ll0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        location = il0.S;
                        location2 = il0.R;
                        ll02 = il0.Q;
                        LX2.c(obj);
                        str = (String) obj;
                        if (str != null) {
                            C1727Qp1 f = ll02.f();
                            if (f != null) {
                                str2 = (String) f.N;
                            }
                        } else {
                            str2 = str;
                        }
                        if (str2 == null) {
                            str2 = AbstractC3830eU.k("lat ", String.format("%.4f", Arrays.copyOf(new Object[]{new Double(location.getLatitude())}, 1)), ", lng ", String.format("%.4f", Arrays.copyOf(new Object[]{new Double(location.getLongitude())}, 1)));
                        }
                        if (location2 == null) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Tum yahan ho: ", str2, "."), true);
                        }
                        StringBuilder m = AbstractC8195vw.m("Abhi fresh fix nahi mila; last dekhi location (", BU2.f((System.currentTimeMillis() - location.getTime()) / 60000, 1L), " min pehle): ", str2);
                        m.append(". Agar ghoom rahe ho to ye purani ho sakti hai.");
                        return AbstractC8195vw.s("success", "message", m.toString(), true);
                    }
                    ll0 = il0.Q;
                    LX2.c(obj);
                }
                Location location3 = (Location) obj;
                g = location3 != null ? g(ll0) : location3;
                if (g != null) {
                    LocationManager locationManager = (LocationManager) ll0.a.getSystemService("location");
                    List m2 = TK.m("gps", "network");
                    if (!m2.isEmpty()) {
                        Iterator it = m2.iterator();
                        while (it.hasNext()) {
                            try {
                                rk1 = Boolean.valueOf(locationManager.isProviderEnabled((String) it.next()));
                            } catch (Throwable th) {
                                rk1 = new RK1(th);
                            }
                            Object obj2 = Boolean.FALSE;
                            if (rk1 instanceof RK1) {
                                rk1 = obj2;
                            }
                            if (((Boolean) rk1).booleanValue()) {
                                s = AbstractC8195vw.s("success", "message", "Location on hai par abhi koi fix nahi mila (andar ho to network fix bhi nahi aata), aur pehle ki koi location bhi yaad nahi. Khule me ya thodi der baad dobara try karo.", false);
                                if (!AbstractC2396Xa2.p("not_found")) {
                                    s.put("_reason", "not_found");
                                }
                                return s;
                            }
                        }
                    }
                    s = AbstractC8195vw.s("success", "message", "Phone ki Location service band hai — quick settings se Location on karo, phir dobara bolo.", false);
                    if (!AbstractC2396Xa2.p("blocked_by_os")) {
                        s.put("_reason", "blocked_by_os");
                    }
                    return s;
                }
                KL0 kl0 = new KL0(ll0, g, null);
                il0.Q = ll0;
                il0.R = location3;
                il0.S = g;
                il0.V = 2;
                Object e = AbstractC6067nP2.e(4000L, kl0, il0);
                if (e == enumC7579tT) {
                    return enumC7579tT;
                }
                location = g;
                LL0 ll03 = ll0;
                location2 = location3;
                obj = e;
                ll02 = ll03;
                str = (String) obj;
                if (str != null) {
                }
                if (str2 == null) {
                }
                if (location2 == null) {
                }
            }
        }
        il0 = new IL0(this, cs);
        Object obj3 = il0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = il0.V;
        String str22 = null;
        if (i != 0) {
        }
        Location location32 = (Location) obj3;
        if (location32 != null) {
        }
        if (g != null) {
        }
    }

    public final boolean j() {
        Context context = this.a;
        return RQ2.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || RQ2.b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public final Location k() {
        Object next;
        if (!j()) {
            return null;
        }
        LocationManager locationManager = (LocationManager) this.a.getSystemService("location");
        try {
            List<String> m = TK.m("gps", "network", "passive");
            ArrayList arrayList = new ArrayList();
            for (String str : m) {
                Location lastKnownLocation = locationManager.isProviderEnabled(str) ? locationManager.getLastKnownLocation(str) : null;
                if (lastKnownLocation != null) {
                    arrayList.add(lastKnownLocation);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    long time = ((Location) next).getTime();
                    do {
                        Object next2 = it.next();
                        long time2 = ((Location) next2).getTime();
                        if (time < time2) {
                            next = next2;
                            time = time2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            return (Location) next;
        } catch (SecurityException unused) {
            return null;
        }
    }

    public final void l(String str) {
        try {
            this.a.getSharedPreferences("maya_location", 0).edit().putString("area", AbstractC1564Pa2.p0(96, str)).putLong("area_ts", System.currentTimeMillis()).apply();
        } catch (Throwable unused) {
        }
    }

    public final void m(Location location) {
        try {
            this.a.getSharedPreferences("maya_location", 0).edit().putFloat("fix_lat", (float) location.getLatitude()).putFloat("fix_lon", (float) location.getLongitude()).putLong("fix_ts", location.getTime() > 0 ? location.getTime() : System.currentTimeMillis()).apply();
        } catch (Throwable unused) {
        }
    }

    public final String n(Location location) {
        Address address;
        Context context = this.a;
        try {
            List<Address> fromLocation = new Geocoder(context, Locale.getDefault()).getFromLocation(location.getLatitude(), location.getLongitude(), 1);
            if (fromLocation == null || (address = (Address) SK.M(fromLocation)) == null) {
                return null;
            }
            String R = SK.R(SK.E(AbstractC6140ni.v(new String[]{address.getSubLocality(), address.getLocality(), address.getAdminArea()})), ", ", null, null, null, 62);
            if (AbstractC2396Xa2.p(R)) {
                R = address.getAddressLine(0);
            }
            if (R == null) {
                return null;
            }
            String obj = AbstractC1564Pa2.s0(R).toString();
            if (obj == null) {
                obj = "";
            }
            if (obj.length() != 0) {
                try {
                    context.getSharedPreferences("maya_ops_place", 0).edit().putString("area", AbstractC1564Pa2.p0(96, obj)).apply();
                } catch (Throwable unused) {
                }
            }
            return R;
        } catch (Exception unused2) {
            return null;
        }
    }
}
