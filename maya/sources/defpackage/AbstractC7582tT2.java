package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import java.util.Iterator;
import java.util.List;

/* renamed from: tT2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7582tT2 {
    public static final void a(EnumC7373se enumC7373se, YT0 yt0, TO to, int i) {
        int i2;
        C7294sK0 c7294sK0 = C7294sK0.c0;
        to.d0(-154516502);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC7373se) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(yt0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c7294sK0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            if (enumC7373se == EnumC7373se.N) {
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C6624pe(enumC7373se, yt0, i, 0);
                    return;
                }
                return;
            }
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            boolean z = enumC7373se == EnumC7373se.P;
            C1589Ph c1589Ph = C1589Ph.a;
            O31 c = C1589Ph.c();
            c1589Ph.a();
            long j = C1589Ph.c().m;
            c1589Ph.a();
            long h = AbstractC5216k03.h(c.t ? 0.22f : 0.16f, C1589Ph.c().h, j);
            c1589Ph.a();
            DS2.a(c7294sK0, new C4097fY(3), AbstractC1416Np2.o(767999489, to, new C6874qe(0.82f * ((Configuration) to.l(AndroidCompositionLocals_androidKt.a)).screenHeightDp, AbstractC6304oM1.b(C1589Ph.b().O * 24), h, j, c, z, context, yt0)), to, ((i3 >> 6) & 14) | 432, 0);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C6624pe(enumC7373se, yt0, i, 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b0, code lost:
    
        if (defpackage.TX2.b(r33.Q(), java.lang.Integer.valueOf(r5)) == false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(int i, String str, long j, TO to, int i2) {
        int i3;
        float f;
        to.d0(-1471325268);
        if ((i2 & 14) == 0) {
            i3 = (to.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to.g(str) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= to.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i4 = i3;
        if ((i4 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f2 = X51.c;
            InterfaceC0216Cb1 q = a.q(c9113zb1, 0.0f, 0.0f, 0.0f, f2, 7);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, 0);
            int i5 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, q);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O) {
                f = f2;
            } else {
                f = f2;
            }
            AbstractC4244g8.n(i5, to, i5, c6060nO3);
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(LZ2.f(d.l(c9113zb1, 22), AbstractC6304oM1.a), ZK.b(0.2f, j), PO2.a);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i6 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, b2);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, e);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            AbstractC2020Tk2.b(String.valueOf(i), null, j, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, i4 & 896, 0, 65018);
            to.r(true);
            AbstractC8216w03.a(to, d.p(c9113zb1, f));
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(str, null, ZK.b(0.92f, C1589Ph.c().p), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, (i4 >> 3) & 14, 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7123re(i, i2, 0, j, str);
        }
    }

    public static String c(int i, String str) {
        return i("var f=find(" + i + "," + h(str) + ");if(!f.el)return {ok:false,why:f.why};var el=f.el;if(el.disabled)return {ok:false,why:'disabled'};try{el.scrollIntoView({block:'center'});}catch(e){}el.click();return {ok:true};");
    }

    public static float d(float f, float f2, float f3, float f4, float f5) {
        float f6 = 0.0f;
        if (f5 <= 0.0f) {
            return 0.0f;
        }
        float f7 = 1.0f;
        if (f5 >= 1.0f) {
            return 1.0f;
        }
        float f8 = f5;
        for (int i = 0; i < 8; i++) {
            float e = e(f, f3, f8) - f5;
            if (Math.abs(e) < 1.0E-5f) {
                return f(f2, f4, f8);
            }
            float f9 = 1;
            float f10 = f9 - f8;
            float c = AbstractC4244g8.c(f9, f3, 3.0f * f8 * f8, AbstractC4244g8.c(f3, f, f10 * 6.0f * f8, f10 * 3.0f * f10 * f));
            if (Math.abs(c) >= 1.0E-6f) {
                f8 -= e / c;
            }
        }
        float f11 = f5;
        for (int i2 = 0; i2 < 40; i2++) {
            float e2 = e(f, f3, f11);
            if (Math.abs(e2 - f5) < 1.0E-5f) {
                return f(f2, f4, f11);
            }
            if (e2 < f5) {
                f6 = f11;
            } else {
                f7 = f11;
            }
            f11 = (f6 + f7) / 2.0f;
        }
        return f(f2, f4, f11);
    }

    public static final float e(float f, float f2, float f3) {
        float f4 = 1 - f3;
        float f5 = 3.0f * f4;
        return (f3 * f3 * f3) + (f5 * f3 * f3 * f2) + (f4 * f5 * f3 * f);
    }

    public static final float f(float f, float f2, float f3) {
        float f4 = 1 - f3;
        float f5 = 3.0f * f4;
        return (f3 * f3 * f3) + (f5 * f3 * f3 * f2) + (f4 * f5 * f3 * f);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x01f5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0178  */
    /* JADX WARN: Type inference failed for: r7v10, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4007fB1 g(String str) {
        int i;
        int i2;
        int i3;
        String str2;
        String str3;
        String str4;
        int i4;
        int i5;
        Integer k;
        Integer k2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = 7;
        int i11 = 1;
        boolean z = false;
        List p = AbstractC8195vw.p("\\s+", 0, AbstractC1564Pa2.s0(str).toString());
        C4007fB1 c4007fB1 = null;
        if (p.size() < 2) {
            return null;
        }
        C4007fB1 c4007fB12 = new C4007fB1();
        int i12 = 6;
        List d0 = AbstractC1564Pa2.d0((CharSequence) p.get(0), new char[]{'/'}, 0, 6);
        if (d0.size() != 8) {
            return null;
        }
        int[] iArr = new int[2];
        Iterator it = d0.iterator();
        int i13 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            int[] iArr2 = c4007fB12.h;
            int[] iArr3 = c4007fB12.a;
            if (hasNext) {
                int i14 = i13 + 1;
                String str5 = (String) it.next();
                int i15 = 7 - i13;
                int length = str5.length();
                int i16 = z ? 1 : 0;
                int i17 = i16;
                ?? r7 = z;
                while (i16 < length) {
                    char charAt = str5.charAt(i16);
                    if (Character.isDigit(charAt)) {
                        i17 = (charAt - '0') + i17;
                        i9 = 1;
                    } else {
                        if (i17 > i10) {
                            return c4007fB1;
                        }
                        int K = AbstractC1564Pa2.K(" pnbrqk", Character.toLowerCase(charAt), r7, r7, i12);
                        if (K <= 0) {
                            i8 = r7;
                            i7 = 1;
                        } else {
                            i7 = 1;
                            i8 = K | ((!Character.isUpperCase(charAt) ? 1 : 0) << 3);
                        }
                        if (i8 == 0) {
                            return null;
                        }
                        int i18 = i8 & 7;
                        if (i18 == i7 && (i15 == 0 || i15 == 7)) {
                            return null;
                        }
                        int i19 = (i15 * 8) + i17;
                        iArr3[i19] = i8;
                        if (i18 == 6) {
                            int i20 = i8 >> 3;
                            i9 = 1;
                            iArr[i20] = iArr[i20] + 1;
                            iArr2[i20] = i19;
                        } else {
                            i9 = 1;
                        }
                        i17 += i9;
                    }
                    i16 += i9;
                    i10 = 7;
                    r7 = 0;
                    c4007fB1 = null;
                    i12 = 6;
                }
                if (i17 != 8) {
                    return null;
                }
                i11 = 1;
                i13 = i14;
                i10 = 7;
                z = false;
                c4007fB1 = null;
                i12 = 6;
            } else {
                int i21 = i11;
                if (iArr[z ? 1 : 0] != i21 || iArr[i21] != i21) {
                    return null;
                }
                String str6 = (String) p.get(i21);
                if (TX2.b(str6, "w")) {
                    i = 0;
                } else {
                    if (!TX2.b(str6, "b")) {
                        return null;
                    }
                    i = 1;
                }
                c4007fB12.b = i;
                String str7 = (String) (2 <= TK.l(p) ? p.get(2) : "-");
                if (AbstractC1564Pa2.y(str7, 'K')) {
                    i2 = 4;
                    if (iArr3[4] == 6 && iArr3[7] == 4) {
                        i3 = 1;
                        if (AbstractC1564Pa2.y(str7, 'Q') && iArr3[i2] == 6 && iArr3[0] == i2) {
                            i3 |= 2;
                        }
                        if (AbstractC1564Pa2.y(str7, 'k') && iArr3[60] == 14 && iArr3[63] == 12) {
                            i3 |= 4;
                        }
                        if (AbstractC1564Pa2.y(str7, 'q') && iArr3[60] == 14 && iArr3[56] == 12) {
                            i3 |= 8;
                        }
                        c4007fB12.c = i3;
                        str2 = (String) (3 > TK.l(p) ? p.get(3) : "-");
                        int i22 = -1;
                        if (!TX2.b(str2, "-")) {
                            if (str2.length() == 2) {
                                int lowerCase = Character.toLowerCase(str2.charAt(0)) - 'a';
                                int charAt2 = str2.charAt(1) - '1';
                                if (lowerCase >= 0 && lowerCase < 8 && charAt2 >= 0 && charAt2 < 8) {
                                    i6 = (charAt2 * 8) + lowerCase;
                                    if (i6 >= 0 && c4007fB12.c(i6, c4007fB12.b)) {
                                        i22 = i6;
                                    }
                                }
                            }
                            i6 = -1;
                            if (i6 >= 0) {
                                i22 = i6;
                            }
                        }
                        c4007fB12.d = i22;
                        str3 = (String) SK.N(4, p);
                        if (str3 != null || (k2 = AbstractC2292Wa2.k(10, str3)) == null || (r1 = k2.intValue()) < 0) {
                            int i23 = 0;
                        }
                        c4007fB12.e = i23;
                        str4 = (String) SK.N(5, p);
                        if (str4 != null || (k = AbstractC2292Wa2.k(10, str4)) == null) {
                            i4 = 1;
                        } else {
                            int intValue = k.intValue();
                            i4 = intValue < 1 ? 1 : intValue;
                        }
                        c4007fB12.f = i4;
                        i5 = c4007fB12.b;
                        if (!c4007fB12.a(iArr2[i5 ^ 1], i5)) {
                            return null;
                        }
                        long j = 0;
                        for (int i24 = 0; i24 < 64; i24++) {
                            int i25 = iArr3[i24];
                            if (i25 != 0) {
                                j ^= AbstractC3781eH2.b[i25][i24];
                            }
                        }
                        if (c4007fB12.b == 1) {
                            j ^= AbstractC3781eH2.c;
                        }
                        long j2 = j ^ AbstractC3781eH2.d[c4007fB12.c];
                        int i26 = c4007fB12.d;
                        if (i26 >= 0) {
                            j2 ^= AbstractC3781eH2.e[i26 & 7];
                        }
                        c4007fB12.g = j2;
                        c4007fB12.p[0] = j2;
                        c4007fB12.q = 1;
                        return c4007fB12;
                    }
                } else {
                    i2 = 4;
                }
                i3 = 0;
                if (AbstractC1564Pa2.y(str7, 'Q')) {
                    i3 |= 2;
                }
                if (AbstractC1564Pa2.y(str7, 'k')) {
                    i3 |= 4;
                }
                if (AbstractC1564Pa2.y(str7, 'q')) {
                    i3 |= 8;
                }
                c4007fB12.c = i3;
                str2 = (String) (3 > TK.l(p) ? p.get(3) : "-");
                int i222 = -1;
                if (!TX2.b(str2, "-")) {
                }
                c4007fB12.d = i222;
                str3 = (String) SK.N(4, p);
                if (str3 != null) {
                }
                int i232 = 0;
                c4007fB12.e = i232;
                str4 = (String) SK.N(5, p);
                if (str4 != null) {
                }
                i4 = 1;
                c4007fB12.f = i4;
                i5 = c4007fB12.b;
                if (!c4007fB12.a(iArr2[i5 ^ 1], i5)) {
                }
            }
        }
    }

    public static String h(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == '\"') {
                sb.append("\\\"");
            } else if (charAt == '\\') {
                sb.append("\\\\");
            } else if (charAt == '\n') {
                sb.append("\\n");
            } else if (charAt == '\r') {
                sb.append("\\r");
            } else if (charAt == '\t') {
                sb.append("\\t");
            } else if (charAt == '<' || charAt < ' ' || charAt == 8232 || charAt == 8233 || charAt == 127) {
                sb.append("\\u");
                AbstractC5857mZ2.a(16);
                sb.append(AbstractC1564Pa2.U(Integer.toString(charAt, 16), 4, '0'));
            } else {
                sb.append(charAt);
            }
        }
        sb.append('\"');
        return sb.toString();
    }

    public static String i(String str) {
        return AbstractC1815Rl1.g("(function(){try{\nvar W=window,D=document;\nif(!W.__mayaPage||!W.__mayaIds){W.__mayaPage=Date.now().toString(36)+Math.random().toString(36).slice(2,8);W.__mayaNext=1;W.__mayaEls={};W.__mayaIds=new WeakMap();}\nfunction T(s,n){s=(s==null?'':String(s)).replace(/\\s+/g,' ').trim();return n&&s.length>n?s.slice(0,n):s;}\nfunction A(el,k){var v=el.getAttribute?el.getAttribute(k):null;return v==null?'':String(v);}\nfunction vis(el){try{if(!el.getClientRects||el.getClientRects().length===0)return false;var s=W.getComputedStyle(el);if(s.visibility==='hidden'||s.display==='none'||parseFloat(s.opacity)===0)return false;var r=el.getBoundingClientRect();return r.width>1&&r.height>1;}catch(e){return false;}}\nfunction byIds(ids){var o=[];ids.split(/\\s+/).forEach(function(i){var e=i?D.getElementById(i):null;if(e)o.push(e.innerText||e.textContent||'');});return o.join(' ');}\nfunction lab(el){var t=A(el,'aria-labelledby');if(t){t=T(byIds(t),120);if(t)return t;}t=T(A(el,'aria-label'),120);if(t)return t;if(el.labels&&el.labels.length){t=T(el.labels[0].innerText||el.labels[0].textContent,120);if(t)return t;}t=T(A(el,'title'),120);if(t)return t;var p=el.parentElement,h=0;while(p&&h<3){t=T(p.innerText,200);if(t&&t.length<=80)return t;p=p.parentElement;h++;}return '';}\nfunction idOf(el){var id=W.__mayaIds.get(el);if(!id){id=W.__mayaNext++;W.__mayaIds.set(el,id);}W.__mayaEls[id]=el;return id;}\nfunction typ(el){var tg=el.tagName.toLowerCase(),t=A(el,'type').toLowerCase();if(tg==='input')return t||'text';if(tg==='button')return t||'submit';return t;}\nfunction desc(el,full){var tg=el.tagName.toLowerCase(),ty=typ(el),role=A(el,'role').toLowerCase(),ce=el.isContentEditable&&tg!=='input'&&tg!=='textarea',o={};\no.id=idOf(el);o.tag=ce?'editable':tg;o.type=ty;o.role=role;o.label=lab(el);\nvar txt='';if(tg==='input'&&(ty==='submit'||ty==='button'||ty==='reset'||ty==='image'))txt=el.value||A(el,'alt');else if(!ce&&tg!=='input'&&tg!=='textarea'&&tg!=='select')txt=el.innerText||el.textContent||'';\nif(!T(txt)&&el.querySelector){var im=el.querySelector('img[alt]');if(im)txt=A(im,'alt');}\no.text=T(txt,100);o.placeholder=T(A(el,'placeholder'),100);o.name=T(A(el,'name'),80);o.hid=T(el.id,80);o.ac=T(A(el,'autocomplete'),60).toLowerCase();o.im=T(A(el,'inputmode'),20).toLowerCase();\no.value='';o.filled=false;o.checked=null;o.sel=-1;o.optEmpty=true;o.options=[];\nif(tg==='select'){o.sel=el.selectedIndex;var op=el.options[el.selectedIndex];o.optEmpty=op?op.value==='':true;var n=full?400:60;for(var i=0;i<el.options.length&&i<n;i++)o.options.push(T(el.options[i].text,50));}\nelse if(ty==='checkbox'||ty==='radio'){if(tg==='input')o.checked=!!el.checked;}\nelse if(role==='checkbox'||role==='radio'||role==='switch'){o.checked=A(el,'aria-checked')==='true';}\nif(tg==='input'&&ty!=='checkbox'&&ty!=='radio'||tg==='textarea'){o.filled=!!el.value;o.value=ty==='password'?'':T(el.value,200);}\nelse if(ce){o.value=T(el.innerText,200);o.filled=!!o.value;}\no.required=!!el.required||A(el,'aria-required')==='true';o.disabled=!!el.disabled||A(el,'aria-disabled')==='true';o.readonly=!!el.readOnly;\no.maxlength=(typeof el.maxLength==='number')?el.maxLength:-1;\no.form=el.form?Array.prototype.indexOf.call(D.forms,el.form):-1;\no.submit=(tg==='button'&&ty==='submit'&&!!el.form)||(tg==='input'&&(ty==='submit'||ty==='image'));\no.href=tg==='a'?T(el.href,200):'';\no.visible=vis(el)||((ty==='checkbox'||ty==='radio')&&!!el.labels&&el.labels.length>0&&vis(el.labels[0]));\nreturn o;}\nfunction find(id,page){if(W.__mayaPage!==page)return {why:'stale'};var el=W.__mayaEls?W.__mayaEls[id]:null;if(!el||!D.contains(el))return {why:'missing'};return {el:el};}\n", str, "}catch(e){return {error:String(e&&e.message||e)};}})()");
    }
}
