package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: Yf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2517Yf extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C2876ag S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2517Yf(C2876ag c2876ag, CS cs, String str) {
        super(2, cs);
        this.S = c2876ag;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2517Yf) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2517Yf(this.S, cs, this.T);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x01b8  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object b;
        LinkedHashMap linkedHashMap;
        AbstractC0550Fh c0446Eh;
        EnumC1277Mh enumC1277Mh;
        List m;
        List<ResolveInfo> list;
        C9127zf c9127zf;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C2876ag c2876ag = this.S;
            this.R = 1;
            b = c2876ag.b(this);
            if (b == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            b = obj;
        }
        List list2 = (List) b;
        C2876ag c2876ag2 = this.S;
        synchronized (c2876ag2.c) {
            LinkedHashMap linkedHashMap2 = c2876ag2.f;
            linkedHashMap = new LinkedHashMap(CP0.e(linkedHashMap2.size()));
            for (Object obj2 : linkedHashMap2.entrySet()) {
                linkedHashMap.put(((Map.Entry) obj2).getKey(), ((C1685Qf) ((Map.Entry) obj2).getValue()).b);
            }
        }
        Map map = AbstractC0862Ih.a;
        String str = this.T;
        if (AbstractC2396Xa2.p(str) || list2.isEmpty()) {
            c0446Eh = new C0446Eh(H30.N);
        } else {
            c0446Eh = AbstractC0862Ih.c(str, list2, linkedHashMap);
            if (c0446Eh instanceof C0446Eh) {
                String a = AbstractC0862Ih.a(str);
                List d0 = AbstractC1564Pa2.d0(a, new char[]{' '}, 0, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : d0) {
                    if (!AbstractC0862Ih.c.contains((String) obj3)) {
                        arrayList.add(obj3);
                    }
                }
                String R = SK.R(arrayList, " ", null, null, null, 62);
                if (!AbstractC2396Xa2.p(R) && !R.equals(a)) {
                    AbstractC0550Fh c = AbstractC0862Ih.c(R, list2, linkedHashMap);
                    if (!(c instanceof C0446Eh) || ((C0446Eh) c).a.size() > ((C0446Eh) c0446Eh).a.size()) {
                        c0446Eh = c;
                    }
                }
            }
        }
        C9127zf c9127zf2 = null;
        if ((c0446Eh instanceof C0238Ch) && ((C0238Ch) c0446Eh).b == EnumC0342Dh.N) {
            C2876ag c2876ag3 = this.S;
            String str2 = this.T;
            c2876ag3.getClass();
            String a2 = AbstractC0862Ih.a(str2);
            synchronized (c2876ag3.c) {
                C1685Qf c1685Qf = (C1685Qf) c2876ag3.f.get(a2);
                if (c1685Qf != null) {
                    c2876ag3.f.put(a2, new C1685Qf(c1685Qf.e + 1, c1685Qf.d, c1685Qf.a, c1685Qf.b, c1685Qf.c));
                    KX2.d(c2876ag3.d, null, 0, new C1789Rf(c2876ag3, null), 3);
                }
            }
        }
        if (c0446Eh instanceof C0446Eh) {
            Map map2 = AbstractC0862Ih.a;
            String a3 = AbstractC0862Ih.a(this.T);
            if (a3.length() != 0) {
                C7314sP0 c7314sP0 = AbstractC0862Ih.b;
                enumC1277Mh = (EnumC1277Mh) c7314sP0.get(a3);
                if (enumC1277Mh == null) {
                    List d02 = AbstractC1564Pa2.d0(a3, new char[]{' '}, 0, 6);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj4 : d02) {
                        if (!AbstractC0862Ih.c.contains((String) obj4)) {
                            arrayList2.add(obj4);
                        }
                    }
                    String R2 = SK.R(arrayList2, " ", null, null, null, 62);
                    if (!R2.equals(a3)) {
                        enumC1277Mh = (EnumC1277Mh) c7314sP0.get(R2);
                    }
                }
                if (enumC1277Mh != null) {
                    Context context = this.S.a;
                    PackageManager packageManager = context.getPackageManager();
                    int e = CP0.e(UK.t(list2, 10));
                    if (e < 16) {
                        e = 16;
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(e);
                    for (Object obj5 : list2) {
                        linkedHashMap3.put(((C9127zf) obj5).a, obj5);
                    }
                    switch (enumC1277Mh.ordinal()) {
                        case 0:
                            m = TK.m(new Intent("android.intent.action.VIEW").setType("image/*"), new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI));
                            break;
                        case 1:
                            m = TK.m(new Intent("android.media.action.STILL_IMAGE_CAMERA"), new Intent("android.media.action.IMAGE_CAPTURE"));
                            break;
                        case 2:
                            m = Collections.singletonList(new Intent("android.settings.SETTINGS"));
                            break;
                        case 3:
                            m = TK.m(new Intent("android.intent.action.DIAL"), new Intent("android.intent.action.VIEW", Uri.parse("tel:")));
                            break;
                        case 4:
                            Uri uri = ContactsContract.Contacts.CONTENT_URI;
                            m = TK.m(new Intent("android.intent.action.VIEW", uri), new Intent("android.intent.action.PICK", uri));
                            break;
                        case 5:
                            m = TK.m(new Intent("android.intent.action.VIEW", Uri.parse("sms:")), new Intent("android.intent.action.SENDTO", Uri.parse("smsto:")));
                            break;
                        case 6:
                            m = Collections.singletonList(new Intent("android.intent.action.VIEW", Uri.parse("https://www.google.com")).addCategory("android.intent.category.BROWSABLE"));
                            break;
                        case 7:
                            m = TK.m(new Intent("android.intent.action.SHOW_ALARMS"), new Intent("android.intent.action.SET_ALARM"));
                            break;
                        case 8:
                            m = Collections.singletonList(new Intent("android.intent.action.SENDTO", Uri.parse("mailto:")));
                            break;
                        case 9:
                            m = Collections.singletonList(new Intent("android.intent.action.VIEW", Uri.parse("content://com.android.calendar/time")));
                            break;
                        default:
                            throw new RuntimeException();
                    }
                    Iterator it = m.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            try {
                                list = packageManager.queryIntentActivities((Intent) it.next(), 0);
                            } catch (Exception e2) {
                                File file = W5.a;
                                IB0.l("APPS role ", enumC1277Mh.name(), " query failed: ", e2.getMessage());
                                list = H30.N;
                            }
                            Iterator<ResolveInfo> it2 = list.iterator();
                            while (it2.hasNext()) {
                                ActivityInfo activityInfo = it2.next().activityInfo;
                                String str3 = activityInfo != null ? activityInfo.packageName : null;
                                if (str3 != null && !str3.equals(context.getPackageName()) && (c9127zf = (C9127zf) linkedHashMap3.get(str3)) != null) {
                                    File file2 = W5.a;
                                    StringBuilder g = AbstractC8232w42.g("APPS role ", enumC1277Mh.name(), " -> ");
                                    g.append(c9127zf.b);
                                    g.append(" (");
                                    g.append(str3);
                                    g.append(")");
                                    W5.c(g.toString());
                                    c9127zf2 = c9127zf;
                                }
                            }
                        }
                    }
                    if (c9127zf2 != null) {
                        return new C0238Ch(c9127zf2, EnumC0342Dh.T);
                    }
                }
            }
            enumC1277Mh = null;
            if (enumC1277Mh != null) {
            }
        }
        return c0446Eh;
    }
}
