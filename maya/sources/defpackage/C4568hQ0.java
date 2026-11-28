package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* renamed from: hQ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4568hQ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6761qB2 R;
    public final /* synthetic */ C0272Cp1 S;
    public final /* synthetic */ IL1 T;
    public final /* synthetic */ C5606lZ1 U;
    public final /* synthetic */ List V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4568hQ0(C6761qB2 c6761qB2, C0272Cp1 c0272Cp1, IL1 il1, C5606lZ1 c5606lZ1, List list, CS cs) {
        super(2, cs);
        this.R = c6761qB2;
        this.S = c0272Cp1;
        this.T = il1;
        this.U = c5606lZ1;
        this.V = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4568hQ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4568hQ0(this.R, this.S, this.T, this.U, this.V, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0420, code lost:
    
        if (r15 < 600) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0506, code lost:
    
        if (r8.isEmpty() != false) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x06ac, code lost:
    
        if (defpackage.AbstractC1564Pa2.d0(r1, r2, r5, 6).size() < 2) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x06ae, code lost:
    
        r7.add(new defpackage.C3358cb0("Offer", 2, defpackage.AbstractC1815Rl1.g("Main heading (\"", defpackage.AbstractC1564Pa2.p0(60, (java.lang.String) defpackage.SK.K(r8)), "\") se pata nahi chalta aap kya dete ho aur kiske liye - service + fayda likho.")));
        r7 = r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0550 A[EDGE_INSN: B:175:0x0550->B:176:0x0550 BREAK  A[LOOP:1: B:155:0x051a->B:170:0x051a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x058e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x059b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03ad A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x03c4  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String str;
        String str2;
        List list;
        int i;
        boolean z;
        Iterator it;
        boolean hasNext;
        List E;
        boolean z2;
        int i2;
        ArrayList arrayList;
        String lowerCase;
        int i3;
        int i4;
        H30 h30;
        EnumC3036bJ0 enumC3036bJ0;
        EnumC3036bJ0 enumC3036bJ02;
        EnumC3036bJ0 enumC3036bJ03;
        LX2.c(obj);
        C3855ea0 c3855ea0 = this.R.b;
        ArrayList arrayList2 = new ArrayList();
        String str3 = c3855ea0.b;
        if (AbstractC2396Xa2.u(str3, "https://", false)) {
            AbstractC3853eZ2.d("HTTPS", "HTTPS hai.", arrayList2);
        } else {
            AbstractC3853eZ2.c("HTTPS", "Page HTTPS pe nahi hai - browser 'Not secure' dikhata hai aur Google isko ranking signal maanta hai.", arrayList2);
        }
        int i5 = c3855ea0.f;
        if (i5 >= 3) {
            AbstractC3853eZ2.e("Redirects", i5 + " redirects ke baad page khula - chain chhoti karo.", arrayList2);
        }
        long j = c3855ea0.e;
        if (j > 1500) {
            AbstractC3853eZ2.e("Server response", AbstractC1815Rl1.f(j, "HTML aane me ", " ms lage (is phone ke network se) - 1500 ms se kam achha hai."), arrayList2);
        }
        C0272Cp1 c0272Cp1 = this.S;
        int i6 = c0272Cp1.s;
        List list2 = c0272Cp1.j;
        boolean z3 = i6 < 30 && list2.isEmpty();
        if (z3) {
            AbstractC3853eZ2.c("Rendering", "HTML me lagbhag koi text nahi mila (" + i6 + " words) - page shayad JavaScript se banta hai. Search engines ko bhi khaali dikh sakta hai; neeche ke kuch checks isi wajah se fail dikhenge.", arrayList2);
        }
        String str4 = c0272Cp1.a;
        if (AbstractC2396Xa2.p(str4)) {
            AbstractC3853eZ2.c("Title", "<title> tag nahi hai.", arrayList2);
        } else if (str4.length() < 15) {
            AbstractC3853eZ2.e("Title", AbstractC8195vw.i("Title bahut chhota hai (", str4.length(), " chars): \"", str4, "\". Service + sheher daalo."), arrayList2);
        } else if (str4.length() > 60) {
            AbstractC3853eZ2.e("Title", "Title " + str4.length() + " chars ka hai - 60 ke baad search result me kat jayega.", arrayList2);
        } else {
            AbstractC3853eZ2.d("Title", AbstractC8195vw.i("Title theek hai (", str4.length(), " chars): \"", str4, "\""), arrayList2);
        }
        String str5 = c0272Cp1.b;
        if (AbstractC2396Xa2.p(str5)) {
            AbstractC3853eZ2.c("Meta description", "Meta description nahi hai - Google khud koi bhi line utha lega.", arrayList2);
        } else if (str5.length() < 70) {
            AbstractC3853eZ2.e("Meta description", "Meta description chhota hai (" + str5.length() + " chars).", arrayList2);
        } else if (str5.length() > 160) {
            AbstractC3853eZ2.e("Meta description", "Meta description " + str5.length() + " chars ka hai - 160 ke baad kat jayega.", arrayList2);
        } else {
            AbstractC3853eZ2.d("Meta description", "Meta description theek hai (" + str5.length() + " chars).", arrayList2);
        }
        int size = list2.size();
        if (size != 0) {
            if (size != 1) {
                AbstractC3853eZ2.e("H1", list2.size() + " H1 headings hain - ek hi rakho, baaki H2 karo.", arrayList2);
            } else {
                AbstractC3853eZ2.d("H1", "Ek H1 hai: \"" + AbstractC1564Pa2.p0(80, (String) list2.get(0)) + "\"", arrayList2);
            }
        } else if (!z3) {
            AbstractC3853eZ2.c("H1", "Page pe koi H1 heading nahi hai.", arrayList2);
        }
        List list3 = c0272Cp1.k;
        if (list3.isEmpty() && !z3) {
            AbstractC3853eZ2.e("H2", "Koi H2 nahi hai - content ko sections me baanto (services, FAQ, area).", arrayList2);
        } else if (!list3.isEmpty()) {
            AbstractC3853eZ2.d("H2", list3.size() + " H2 headings hain.", arrayList2);
        }
        String str6 = c0272Cp1.c;
        if (AbstractC1564Pa2.x(str6, "noindex", true)) {
            AbstractC3853eZ2.c("Indexing", "Meta robots me 'noindex' hai (\"" + str6 + "\") - ye page Google me aayega hi nahi.", arrayList2);
        }
        IL1 il1 = this.T;
        if (!il1.a) {
            AbstractC3853eZ2.e("robots.txt", "robots.txt nahi mila ya khula nahi - blocking ka pata nahi chal saka.", arrayList2);
        } else if (il1.b) {
            AbstractC3853eZ2.c("robots.txt", "robots.txt me 'Disallow: /' hai - poori site crawlers ke liye band hai.", arrayList2);
        } else if (il1.c) {
            AbstractC3853eZ2.c("robots.txt", "robots.txt is page ko crawl karne se rok raha hai.", arrayList2);
        } else {
            AbstractC3853eZ2.d("robots.txt", "robots.txt is page ko nahi rokta.", arrayList2);
        }
        C5606lZ1 c5606lZ1 = this.U;
        boolean z4 = c5606lZ1.f;
        String str7 = z4 ? " (file badi thi - sirf 512 KB tak gine)" : "";
        boolean z5 = c5606lZ1.a;
        if (!z5) {
            String str8 = c5606lZ1.e;
            if (str8.length() > 0) {
                AbstractC3853eZ2.e("Sitemap", "sitemap.xml mila par padha nahi gaya (" + str8 + ") - plain XML sitemap bhi rakho; hai ya nahi, ye main confirm nahi kar saki.", arrayList2);
                str = "";
                if (z5 && il1.a && il1.d.isEmpty()) {
                    AbstractC3853eZ2.e("Sitemap", "robots.txt me 'Sitemap:' line nahi hai - ek line jod do.", arrayList2);
                }
                str2 = c0272Cp1.d;
                if (AbstractC2396Xa2.p(str2)) {
                    AbstractC3853eZ2.e("Canonical", "Canonical tag nahi hai - duplicate URLs (?utm, /index.html) alag page gine ja sakte hain.", arrayList2);
                } else if (AbstractC3853eZ2.j(str2).equals(AbstractC3853eZ2.j(str3))) {
                    AbstractC3853eZ2.d("Canonical", "Canonical set hai.", arrayList2);
                } else {
                    AbstractC3853eZ2.e("Canonical", "Canonical doosre domain ko point karta hai: ".concat(str2), arrayList2);
                }
                if (c0272Cp1.f) {
                    AbstractC3853eZ2.d("Mobile", "Viewport tag hai.", arrayList2);
                } else {
                    AbstractC3853eZ2.c("Mobile", "Viewport meta tag nahi hai - mobile pe page desktop jaisa chhota dikhega.", arrayList2);
                }
                if (AbstractC2396Xa2.p(c0272Cp1.e)) {
                    AbstractC3853eZ2.e("Language", "<html lang=\"…\"> set nahi hai.", arrayList2);
                }
                if (!AbstractC2396Xa2.p(c0272Cp1.g) || AbstractC2396Xa2.p(c0272Cp1.i)) {
                    AbstractC3853eZ2.e("Social preview", "Open Graph tags adhoore hain (og:title / og:image) - WhatsApp aur Facebook pe link ka preview khaali aayega.", arrayList2);
                } else {
                    AbstractC3853eZ2.d("Social preview", "Open Graph title aur image hain.", arrayList2);
                }
                list = c0272Cp1.q;
                if (list.isEmpty()) {
                    AbstractC3853eZ2.e("Structured data", "Koi JSON-LD schema nahi mila - local business ke liye LocalBusiness (naam, address, phone, timing) aur FAQPage lagao.", arrayList2);
                } else {
                    AbstractC3853eZ2.d("Structured data", "Schema mila: ".concat(SK.R(SK.l0(list, 5), ", ", null, null, null, 62)), arrayList2);
                }
                if (!z3) {
                    if (i6 < 250) {
                        AbstractC3853eZ2.e("Content", "Page pe sirf " + i6 + " words hain - service, area, process aur FAQ likho.", arrayList2);
                    } else {
                        AbstractC3853eZ2.d("Content", i6 + " words ka content hai.", arrayList2);
                    }
                }
                i = c0272Cp1.l;
                if (i > 0) {
                    int i7 = c0272Cp1.m;
                    if (i7 > 0) {
                        AbstractC3853eZ2.e("Images", i + " me se " + i7 + " images me alt text nahi hai.", arrayList2);
                    } else {
                        AbstractC3853eZ2.d("Images", "Sab " + i + " images me alt attribute hai.", arrayList2);
                    }
                }
                if (c0272Cp1.n == 0 && !z3) {
                    AbstractC3853eZ2.e("Internal links", "Is page se site ke kisi aur page ka link nahi hai.", arrayList2);
                }
                List list4 = this.V;
                z = !list4.isEmpty();
                H30 h302 = H30.N;
                if (z) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it2 = list4.iterator();
                    while (true) {
                        boolean hasNext2 = it2.hasNext();
                        enumC3036bJ0 = EnumC3036bJ0.P;
                        enumC3036bJ02 = EnumC3036bJ0.O;
                        enumC3036bJ03 = EnumC3036bJ0.Q;
                        if (!hasNext2) {
                            break;
                        }
                        Object next = it2.next();
                        int i8 = ((YI0) next).b;
                        if (i8 == -1) {
                            enumC3036bJ0 = enumC3036bJ03;
                        } else {
                            if (i8 != 0 && i8 != 404 && i8 != 410) {
                                if (i8 != 401 && i8 != 403 && i8 != 429 && i8 != 451 && i8 != 405 && i8 != 406 && i8 != 999) {
                                    if (200 <= i8 && i8 < 400) {
                                        enumC3036bJ0 = EnumC3036bJ0.N;
                                    } else if (500 <= i8) {
                                    }
                                }
                            }
                            enumC3036bJ0 = enumC3036bJ02;
                        }
                        Object obj2 = linkedHashMap.get(enumC3036bJ0);
                        if (obj2 == null) {
                            obj2 = new ArrayList();
                            linkedHashMap.put(enumC3036bJ0, obj2);
                        }
                        ((List) obj2).add(next);
                    }
                    List list5 = (List) linkedHashMap.get(enumC3036bJ02);
                    if (list5 == null) {
                        list5 = h302;
                    }
                    List list6 = (List) linkedHashMap.get(enumC3036bJ0);
                    if (list6 == null) {
                        list6 = h302;
                    }
                    List list7 = (List) linkedHashMap.get(enumC3036bJ03);
                    if (list7 == null) {
                        list7 = h302;
                    }
                    int size2 = list4.size() - list7.size();
                    StringBuilder sb = new StringBuilder();
                    if (!list6.isEmpty()) {
                        AbstractC8232w42.m(" ", list6.size(), " links ka check nahi ho paaya (site bots ko rokti hai): ", sb);
                        sb.append(SK.R(SK.l0(list6, 3), "; ", null, null, C3315cQ1.m0, 30));
                        sb.append('.');
                    }
                    if (!list7.isEmpty()) {
                        AbstractC8232w42.m(" ", list7.size(), " links private/local address pe the - unhe request nahi bheji.", sb);
                    }
                    if (list5.isEmpty()) {
                        AbstractC3853eZ2.d("Links", size2 + " links check kiye (sample), koi toota nahi mila." + ((Object) sb), arrayList2);
                    } else {
                        AbstractC3853eZ2.c("Links", size2 + " me se " + list5.size() + " links toote hain: " + SK.R(SK.l0(list5, 5), "; ", null, null, C3315cQ1.n0, 30) + "." + ((Object) sb), arrayList2);
                    }
                }
                List list8 = KS.a;
                if (c0272Cp1.s < 30) {
                    h30 = h302;
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                it = c0272Cp1.v.iterator();
                while (true) {
                    hasNext = it.hasNext();
                    List list9 = KS.a;
                    if (!hasNext) {
                        break;
                    }
                    Object next2 = it.next();
                    String str9 = (String) next2;
                    List list10 = KS.a;
                    if (!(list10 instanceof Collection) || !list10.isEmpty()) {
                        Iterator it3 = list10.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            if (KS.a(str9, (String) it3.next())) {
                                arrayList4.add(next2);
                                break;
                            }
                        }
                    }
                }
                E = SK.E(arrayList4);
                if (E.isEmpty()) {
                    arrayList3.add(new C3358cb0("Call to action", 3, "Koi saaf call-to-action button ya link nahi mila ('Book', 'Call', 'Get quote', 'WhatsApp'...). Visitor ko pata hi nahi agla kadam kya hai."));
                } else {
                    arrayList3.add(new C3358cb0("Call to action", 1, "CTA mila: ".concat(SK.R(SK.l0(E, 4), ", ", null, null, BR.T, 30))));
                }
                boolean z6 = c0272Cp1.x;
                boolean z7 = c0272Cp1.w;
                z2 = !z7 || z6;
                i2 = c0272Cp1.u;
                if (i2 != 0 && !z2) {
                    arrayList3.add(new C3358cb0("Lead capture", 3, "Na form hai, na click-to-call, na WhatsApp link - is page se enquiry aane ka koi raasta nahi."));
                } else if (z2) {
                    arrayList3.add(new C3358cb0("Lead capture", 1, SK.R(AbstractC6140ni.v(new String[]{i2 > 0 ? "form" : null, z7 ? "click-to-call" : null, z6 ? "WhatsApp link" : null}), " + ", null, null, null, 62).concat(" hai.")));
                } else {
                    arrayList3.add(new C3358cb0("Lead capture", 2, "Form hai, par click-to-call ya WhatsApp link nahi - mobile pe log form se zyada seedha message karte hain."));
                }
                String lowerCase2 = c0272Cp1.t.toLowerCase(Locale.ROOT);
                arrayList = new ArrayList();
                for (Object obj3 : KS.b) {
                    if (KS.a(lowerCase2, (String) obj3)) {
                        arrayList.add(obj3);
                    }
                }
                if (arrayList.isEmpty()) {
                    arrayList3.add(new C3358cb0("Trust", 2, "Reviews, testimonials, experience, guarantee ya clients jaisa koi trust signal page pe nahi dikha."));
                } else {
                    arrayList3.add(new C3358cb0("Trust", 1, "Trust signals mile: ".concat(SK.R(SK.l0(arrayList, 4), ", ", null, null, null, 62))));
                }
                String str10 = (String) SK.M(list2);
                lowerCase = (str10 == null ? str : str10).toLowerCase(Locale.ROOT);
                h30 = arrayList3;
                if (lowerCase.length() > 0) {
                    List<String> list11 = KS.c;
                    if ((list11 instanceof Collection) && list11.isEmpty()) {
                        i4 = 1;
                        i3 = 0;
                    } else {
                        for (String str11 : list11) {
                            if (lowerCase.equals(str11)) {
                                break;
                            }
                            if (AbstractC2396Xa2.u(lowerCase, str11 + " ", false)) {
                                break;
                            }
                        }
                        i3 = 0;
                        i4 = 1;
                    }
                    char[] cArr = new char[i4];
                    cArr[i3] = ' ';
                    h30 = arrayList3;
                }
                return SK.d0(h30, arrayList2);
            }
        }
        if (!z5) {
            AbstractC3853eZ2.e("Sitemap", "sitemap.xml nahi mila - banao aur Search Console me submit karo.", arrayList2);
            str = "";
            if (z5) {
                AbstractC3853eZ2.e("Sitemap", "robots.txt me 'Sitemap:' line nahi hai - ek line jod do.", arrayList2);
            }
            str2 = c0272Cp1.d;
            if (AbstractC2396Xa2.p(str2)) {
            }
            if (c0272Cp1.f) {
            }
            if (AbstractC2396Xa2.p(c0272Cp1.e)) {
            }
            if (AbstractC2396Xa2.p(c0272Cp1.g)) {
            }
            AbstractC3853eZ2.e("Social preview", "Open Graph tags adhoore hain (og:title / og:image) - WhatsApp aur Facebook pe link ka preview khaali aayega.", arrayList2);
            list = c0272Cp1.q;
            if (list.isEmpty()) {
            }
            if (!z3) {
            }
            i = c0272Cp1.l;
            if (i > 0) {
            }
            if (c0272Cp1.n == 0) {
                AbstractC3853eZ2.e("Internal links", "Is page se site ke kisi aur page ka link nahi hai.", arrayList2);
            }
            List list42 = this.V;
            z = !list42.isEmpty();
            H30 h3022 = H30.N;
            if (z) {
            }
            List list82 = KS.a;
            if (c0272Cp1.s < 30) {
            }
            ArrayList arrayList32 = new ArrayList();
            ArrayList arrayList42 = new ArrayList();
            it = c0272Cp1.v.iterator();
            while (true) {
                hasNext = it.hasNext();
                List list92 = KS.a;
                if (!hasNext) {
                }
            }
            E = SK.E(arrayList42);
            if (E.isEmpty()) {
            }
            boolean z62 = c0272Cp1.x;
            boolean z72 = c0272Cp1.w;
            if (z72) {
            }
            i2 = c0272Cp1.u;
            if (i2 != 0) {
            }
            if (z2) {
            }
            String lowerCase22 = c0272Cp1.t.toLowerCase(Locale.ROOT);
            arrayList = new ArrayList();
            while (r3.hasNext()) {
            }
            if (arrayList.isEmpty()) {
            }
            String str102 = (String) SK.M(list2);
            lowerCase = (str102 == null ? str : str102).toLowerCase(Locale.ROOT);
            h30 = arrayList32;
            if (lowerCase.length() > 0) {
            }
            return SK.d0(h30, arrayList2);
        }
        boolean z8 = c5606lZ1.d;
        String str12 = c5606lZ1.b;
        int i9 = c5606lZ1.c;
        if (z8) {
            str = "";
            StringBuilder l = AbstractC8195vw.l("Sitemap index mila (", i9, z4 ? "+" : "", " sitemaps): ", str12);
            l.append(str7);
            AbstractC3853eZ2.d("Sitemap", l.toString(), arrayList2);
        } else {
            str = "";
            StringBuilder l2 = AbstractC8195vw.l("Sitemap mila, ", i9, z4 ? "+" : str, " URLs: ", str12);
            l2.append(str7);
            AbstractC3853eZ2.d("Sitemap", l2.toString(), arrayList2);
        }
        if (z5) {
        }
        str2 = c0272Cp1.d;
        if (AbstractC2396Xa2.p(str2)) {
        }
        if (c0272Cp1.f) {
        }
        if (AbstractC2396Xa2.p(c0272Cp1.e)) {
        }
        if (AbstractC2396Xa2.p(c0272Cp1.g)) {
        }
        AbstractC3853eZ2.e("Social preview", "Open Graph tags adhoore hain (og:title / og:image) - WhatsApp aur Facebook pe link ka preview khaali aayega.", arrayList2);
        list = c0272Cp1.q;
        if (list.isEmpty()) {
        }
        if (!z3) {
        }
        i = c0272Cp1.l;
        if (i > 0) {
        }
        if (c0272Cp1.n == 0) {
        }
        List list422 = this.V;
        z = !list422.isEmpty();
        H30 h30222 = H30.N;
        if (z) {
        }
        List list822 = KS.a;
        if (c0272Cp1.s < 30) {
        }
        ArrayList arrayList322 = new ArrayList();
        ArrayList arrayList422 = new ArrayList();
        it = c0272Cp1.v.iterator();
        while (true) {
            hasNext = it.hasNext();
            List list922 = KS.a;
            if (!hasNext) {
            }
        }
        E = SK.E(arrayList422);
        if (E.isEmpty()) {
        }
        boolean z622 = c0272Cp1.x;
        boolean z722 = c0272Cp1.w;
        if (z722) {
        }
        i2 = c0272Cp1.u;
        if (i2 != 0) {
        }
        if (z2) {
        }
        String lowerCase222 = c0272Cp1.t.toLowerCase(Locale.ROOT);
        arrayList = new ArrayList();
        while (r3.hasNext()) {
        }
        if (arrayList.isEmpty()) {
        }
        String str1022 = (String) SK.M(list2);
        lowerCase = (str1022 == null ? str : str1022).toLowerCase(Locale.ROOT);
        h30 = arrayList322;
        if (lowerCase.length() > 0) {
        }
        return SK.d0(h30, arrayList2);
    }
}
