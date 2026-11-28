package defpackage;

import android.content.Context;
import com.getmaya.android.agentic.HunterSttNative;
import com.getmaya.android.automation.MayaNotificationListener;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class I21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Object R;
    public Serializable S;
    public String T;
    public Object U;
    public Object V;
    public Object W;
    public Object X;
    public Object Y;
    public Object Z;
    public Serializable a0;
    public Object b0;
    public Object c0;
    public Object d0;
    public String e0;
    public Object f0;
    public Object g0;
    public Object h0;
    public Object i0;
    public String j0;
    public VU1 k0;
    public long l0;
    public boolean m0;
    public int n0;
    public /* synthetic */ Object o0;
    public final /* synthetic */ MayaForegroundService p0;
    public final /* synthetic */ boolean q0;
    public final /* synthetic */ boolean r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I21(MayaForegroundService mayaForegroundService, boolean z, boolean z2, CS cs) {
        super(2, cs);
        this.p0 = mayaForegroundService;
        this.q0 = z;
        this.r0 = z2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((I21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        I21 i21 = new I21(this.p0, this.q0, this.r0, cs);
        i21.o0 = obj;
        return i21;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x1ea6, code lost:
    
        if (r4 != false) goto L808;
     */
    /* JADX WARN: Code restructure failed: missing block: B:599:0x115b, code lost:
    
        if (r3.m() == true) goto L308;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x1e6c, code lost:
    
        if (defpackage.AbstractC2396Xa2.p(r8) == false) goto L787;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x1dc3  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x1d9a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x1d62  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x1d5a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x1d3b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x1bd5  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x1c61  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x1d53  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x1beb  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x1afd  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x1b03  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x1b09  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x1b4b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x1d60  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x1b21  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x19c4  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x1d76  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x1a52 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x1a53  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x1db5  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x19c9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x1dbe  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x188d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x188e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x1e27  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x1e47  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x178a  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x17f8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:410:0x17f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x1e77  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x16ba  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x1e8a  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x1711 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:487:0x1712  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x1647 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:549:0x1648  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x0b90  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0bb2  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x1156  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x1eb2  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x1165  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x1eba  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x11c5  */
    /* JADX WARN: Removed duplicated region for block: B:629:0x11ce  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x11d7  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x11f6  */
    /* JADX WARN: Removed duplicated region for block: B:644:0x11ff  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x1208  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x1ed7  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x1227  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x1236  */
    /* JADX WARN: Removed duplicated region for block: B:661:0x123c  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x1244  */
    /* JADX WARN: Removed duplicated region for block: B:668:0x1456  */
    /* JADX WARN: Removed duplicated region for block: B:672:0x14c2  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x14e7  */
    /* JADX WARN: Removed duplicated region for block: B:685:0x14fc  */
    /* JADX WARN: Removed duplicated region for block: B:688:0x1505  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x1ee2  */
    /* JADX WARN: Removed duplicated region for block: B:691:0x1516  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x1546  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x1562  */
    /* JADX WARN: Removed duplicated region for block: B:700:0x151a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:710:0x145a  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x1239  */
    /* JADX WARN: Removed duplicated region for block: B:721:0x115e  */
    /* JADX WARN: Removed duplicated region for block: B:735:0x0b46 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:745:0x096f  */
    /* JADX WARN: Removed duplicated region for block: B:748:0x0983  */
    /* JADX WARN: Removed duplicated region for block: B:751:0x099a  */
    /* JADX WARN: Removed duplicated region for block: B:754:0x09ed  */
    /* JADX WARN: Removed duplicated region for block: B:757:0x0a08  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x1f71  */
    /* JADX WARN: Removed duplicated region for block: B:760:0x0ac0  */
    /* JADX WARN: Removed duplicated region for block: B:763:0x0acb  */
    /* JADX WARN: Removed duplicated region for block: B:766:0x0b04 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:767:0x0b05  */
    /* JADX WARN: Removed duplicated region for block: B:768:0x0ac2  */
    /* JADX WARN: Removed duplicated region for block: B:769:0x09a6  */
    /* JADX WARN: Removed duplicated region for block: B:770:0x0986  */
    /* JADX WARN: Removed duplicated region for block: B:771:0x0972  */
    /* JADX WARN: Removed duplicated region for block: B:775:0x0909  */
    /* JADX WARN: Removed duplicated region for block: B:777:0x0920  */
    /* JADX WARN: Removed duplicated region for block: B:785:0x08cc  */
    /* JADX WARN: Removed duplicated region for block: B:789:0x0900 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x1f9b  */
    /* JADX WARN: Removed duplicated region for block: B:793:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:796:0x0866  */
    /* JADX WARN: Removed duplicated region for block: B:802:0x08a1  */
    /* JADX WARN: Removed duplicated region for block: B:805:0x0790  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x1fb7  */
    /* JADX WARN: Removed duplicated region for block: B:838:0x0777 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:843:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:849:0x0712  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x1fd5  */
    /* JADX WARN: Removed duplicated region for block: B:853:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:863:0x0741  */
    /* JADX WARN: Removed duplicated region for block: B:872:0x06cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:876:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:878:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x1fae  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x1f92  */
    /* JADX WARN: Removed duplicated region for block: B:895:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x1eb7  */
    /* JADX WARN: Removed duplicated region for block: B:909:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:911:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:924:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:927:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:930:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:934:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:938:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x1e7c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x1e66  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x1e2a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x1d36  */
    /* JADX WARN: Type inference failed for: r5v176 */
    /* JADX WARN: Type inference failed for: r5v177, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r5v178 */
    /* JADX WARN: Type inference failed for: r6v198 */
    /* JADX WARN: Type inference failed for: r6v199, types: [CS, lT, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v200 */
    /* JADX WARN: Type inference failed for: r7v169, types: [Ef0] */
    /* JADX WARN: Type inference failed for: r7v178, types: [Ef0] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        Object i;
        InterfaceC7329sT interfaceC7329sT2;
        V41 v41;
        Object i1;
        InterfaceC7329sT interfaceC7329sT3;
        V41 v412;
        UG1 ug1;
        String str;
        Object J;
        AbstractC5032jH0 abstractC5032jH0;
        Object g;
        UG1 ug12;
        InterfaceC7329sT interfaceC7329sT4;
        long longValue;
        String str2;
        InterfaceC7329sT interfaceC7329sT5;
        V41 v413;
        long j;
        Object q;
        InterfaceC1974Sz0 interfaceC1974Sz0;
        Object f;
        Object h;
        Object W;
        Object l;
        AbstractC2482Xw0 abstractC2482Xw0;
        Object n;
        String str3;
        MayaForegroundService mayaForegroundService;
        String j2;
        String str4;
        C1929So f2;
        LA2 la2;
        X62 x62;
        String str5;
        int i2;
        Object h2;
        EnumC7579tT enumC7579tT;
        InterfaceC7329sT interfaceC7329sT6;
        Z71 z71;
        C1742Qt0 c1742Qt0;
        UG1 ug13;
        String str6;
        AtomicReference atomicReference;
        Context context;
        X62 x622;
        String str7;
        C9114zb2 c9114zb2;
        LL0 ll0;
        V41 v414;
        C4536hI0 r;
        UG1 ug14;
        String str8;
        Z71 z712;
        AtomicReference atomicReference2;
        String str9;
        C4536hI0 c4536hI0;
        Context context2;
        V41 v415;
        R72 r72;
        C5843mW0 c5843mW0;
        C5843mW0 c5843mW02;
        WW0 ww0;
        WW0 ww02;
        YQ1 yq1;
        YQ1 yq12;
        C5843mW0 c5843mW03;
        C5843mW0 c5843mW04;
        WW0 ww03;
        C5843mW0 c5843mW05;
        C5843mW0 c5843mW06;
        C5843mW0 c5843mW07;
        WW0 ww04;
        C5843mW0 c5843mW08;
        C0157Bm2 c0157Bm2;
        I21 i21;
        S5 s5;
        boolean z;
        UG1 ug15;
        C0157Bm2 c0157Bm22;
        Context context3;
        C4536hI0 c4536hI02;
        String str10;
        String str11;
        AtomicReference atomicReference3;
        Z71 z713;
        V41 v416;
        List q0;
        String n2;
        String str12;
        String l2;
        boolean s;
        Serializable a;
        String str13;
        String str14;
        InterfaceC7329sT interfaceC7329sT7;
        C4536hI0 c4536hI03;
        Object h3;
        EnumC7579tT enumC7579tT2;
        C0157Bm2 c0157Bm23;
        V41 v417;
        UG1 ug16;
        AtomicReference atomicReference4;
        Context context4;
        String str15;
        Z71 z714;
        String str16;
        C0157Bm2 c0157Bm24;
        Context context5;
        boolean z2;
        String str17;
        String str18;
        V41 v418;
        EnumC7579tT enumC7579tT3;
        InterfaceC7329sT interfaceC7329sT8;
        C4536hI0 c4536hI04;
        UG1 ug17;
        String str19;
        String str20;
        Z71 z715;
        AtomicReference atomicReference5;
        String str21;
        String str22;
        C0267Co0 c0267Co0;
        DH dh;
        AS as;
        C9109za1 c9109za1;
        C4796iK1 c4796iK1;
        OP1 op1;
        DH dh2;
        C5166jo2 c5166jo2;
        C6323oR0 c6323oR0;
        S5 s52;
        C9109za1 c9109za12;
        C4796iK1 c4796iK12;
        OP1 op12;
        DH dh3;
        C5166jo2 c5166jo22;
        C6323oR0 c6323oR02;
        MayaForegroundService mayaForegroundService2;
        String str23;
        AS as2;
        AS as3;
        AS as4;
        YQ1 yq13;
        AS as5;
        YQ1 yq14;
        AS as6;
        YQ1 yq15;
        AS as7;
        YQ1 yq16;
        AS as8;
        YQ1 yq17;
        AS as9;
        String str24;
        String str25;
        String str26;
        String str27;
        String str28;
        String str29;
        String str30;
        EnumC7579tT enumC7579tT4;
        InterfaceC7329sT interfaceC7329sT9;
        V41 v419;
        String str31;
        String str32;
        String str33;
        boolean z3;
        Object h4;
        String str34;
        Serializable a2;
        UG1 ug18;
        EnumC7579tT enumC7579tT5;
        V41 v4110;
        InterfaceC7329sT interfaceC7329sT10;
        String str35;
        Context context6;
        Z71 z716;
        AtomicReference atomicReference6;
        C4536hI0 c4536hI05;
        C0157Bm2 c0157Bm25;
        String str36;
        String str37;
        String str38;
        String str39;
        String str40;
        UG1 ug19;
        EnumC7579tT enumC7579tT6;
        InterfaceC7329sT interfaceC7329sT11;
        String str41;
        V41 v4111;
        String str42;
        String str43;
        String str44;
        boolean z4;
        Object h5;
        boolean z5;
        UG1 ug110;
        Serializable a3;
        EnumC7579tT enumC7579tT7;
        String str45;
        UG1 ug111;
        String str46;
        C0157Bm2 c0157Bm26;
        C4536hI0 c4536hI06;
        V41 v4112;
        String str47;
        InterfaceC7329sT interfaceC7329sT12;
        AtomicReference atomicReference7;
        String str48;
        Z71 z717;
        String str49;
        Context context7;
        String str50;
        String str51;
        Set set;
        C7294sK0 c7294sK0;
        String str52;
        String str53;
        EnumC7579tT enumC7579tT8;
        UG1 ug112;
        V41 v4113;
        boolean z6;
        String str54;
        AtomicReference atomicReference8;
        Z71 z718;
        C7294sK0 c7294sK02;
        Set set2;
        C4536hI0 c4536hI07;
        Context context8;
        String str55;
        String str56;
        boolean z7;
        Object B;
        EnumC7579tT enumC7579tT9;
        EnumC7579tT enumC7579tT10;
        C4536hI0 c4536hI08;
        Z71 z719;
        String str57;
        InterfaceC7329sT interfaceC7329sT13;
        String str58;
        Set set3;
        UG1 ug113;
        AtomicReference atomicReference9;
        Context context9;
        String str59;
        C7294sK0 c7294sK03;
        String str60;
        VU1 vu1;
        String b;
        String str61;
        String str62;
        Set set4;
        C7294sK0 c7294sK04;
        InterfaceC7329sT interfaceC7329sT14;
        boolean z8;
        Object h6;
        Z71 z7110;
        String str63;
        UG1 ug114;
        V41 v4114;
        String str64;
        VU1 vu12;
        String str65;
        Context context10;
        InterfaceC7329sT interfaceC7329sT15;
        Serializable a4;
        EnumC7579tT enumC7579tT11;
        boolean z9;
        AtomicReference atomicReference10;
        Z71 z7111;
        Context context11;
        C4536hI0 c4536hI09;
        UG1 ug115;
        V41 v4115;
        String str66;
        String str67;
        C0157Bm2 c0157Bm27;
        String str68;
        String str69;
        String str70;
        String str71;
        String str72;
        String str73;
        Set set5;
        Set set6;
        InterfaceC0439Ef0 interfaceC0439Ef0;
        UG1 ug116;
        String str74;
        TG1 tg1;
        Z71 z7112;
        TG1 tg12;
        V41 v4116;
        EnumC7579tT enumC7579tT12;
        UG1 ug117;
        Context context12;
        UG1 ug118;
        C4536hI0 c4536hI010;
        UG1 ug119;
        Set set7;
        AtomicReference atomicReference11;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        Z71 z7113;
        Context context13;
        C0157Bm2 c0157Bm28;
        TG1 tg13;
        V41 v4117;
        String str75;
        Set set8;
        boolean z10;
        Object h7;
        String name;
        Serializable a5;
        EnumC7579tT enumC7579tT13;
        AtomicReference atomicReference12;
        Set set9;
        C0157Bm2 c0157Bm29;
        UG1 ug120;
        Serializable serializable;
        V41 v4118;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        TG1 tg14;
        Context context14;
        String str76;
        C4536hI0 c4536hI011;
        String str77;
        String str78;
        Z71 z7114;
        Throwable a6;
        EnumC4457gz0 enumC4457gz0;
        EnumC4457gz0 enumC4457gz02;
        String str79;
        String str80;
        String str81;
        EnumC7579tT enumC7579tT14;
        Context context15;
        String str82;
        String str83;
        V41 v4119;
        String str84;
        C0157Bm2 c0157Bm210;
        AtomicReference atomicReference13;
        Set set10;
        String str85;
        InterfaceC0439Ef0 interfaceC0439Ef04;
        EnumC4457gz0 enumC4457gz03;
        boolean z11;
        UG1 ug121;
        Z71 z7115;
        String str86;
        V41 v4120;
        Object h8;
        EnumC7579tT enumC7579tT15;
        String str87;
        AtomicReference atomicReference14;
        C0157Bm2 c0157Bm211;
        String str88;
        String str89;
        String str90;
        String str91;
        C4536hI0 c4536hI012;
        String str92;
        Set set11;
        String str93;
        String str94;
        UG1 ug122;
        EnumC4457gz0 enumC4457gz04;
        Context context16;
        InterfaceC0439Ef0 interfaceC0439Ef05;
        YJ0 yj0;
        Object t0;
        String str95;
        String str96;
        String str97;
        String str98;
        AtomicReference atomicReference15;
        C4536hI0 c4536hI013;
        String str99;
        Z71 z7116;
        InterfaceC0439Ef0 interfaceC0439Ef06;
        Set set12;
        String str100;
        String str101;
        String str102;
        Context context17;
        UG1 ug123;
        C0157Bm2 c0157Bm212;
        YJ0 yj02;
        V41 v4121;
        EnumC4457gz0 enumC4457gz05;
        InterfaceC0439Ef0 interfaceC0439Ef07;
        Set set13;
        X7 x7;
        UG1 ug124;
        String str103;
        String str104;
        C7266sD0 g2;
        String str105;
        String str106;
        boolean z12;
        String e;
        AS as10;
        AS as11;
        AS as12;
        AS as13;
        C1727Qp1 c1727Qp1;
        ?? r6;
        String str107;
        ?? r5;
        boolean z13;
        boolean z14;
        AS as14;
        AS as15;
        AS as16;
        AS as17;
        MayaForegroundService mayaForegroundService3;
        U41 u41;
        MayaForegroundService mayaForegroundService4;
        U41 u412;
        EnumC7579tT enumC7579tT16 = EnumC7579tT.N;
        switch (this.n0) {
            case 0:
                LX2.c(obj);
                interfaceC7329sT = (InterfaceC7329sT) this.o0;
                if (this.p0.i2) {
                    M92 m92 = MayaForegroundService.D5;
                    if (m92.getValue() == EnumC5732m41.O) {
                        m92.i(EnumC5732m41.N);
                    }
                    return C0589Fq2.a;
                }
                IW1 d = IW1.g.d(this.p0.getApplicationContext());
                this.o0 = interfaceC7329sT;
                this.n0 = 1;
                i = AbstractC7070rQ2.i(d.f, this);
                if (i == enumC7579tT16) {
                    return enumC7579tT16;
                }
                V41 v4122 = (V41) i;
                MayaForegroundService mayaForegroundService5 = this.p0;
                v4122.getClass();
                mayaForegroundService5.c0 = true;
                this.p0.U = 2.0f;
                this.p0.V = 95;
                this.p0.L2 = v4122.d() * 1000;
                MayaForegroundService.y6.i(Boolean.FALSE);
                if (this.q0) {
                    MayaForegroundService mayaForegroundService6 = this.p0;
                    this.o0 = interfaceC7329sT;
                    this.R = v4122;
                    this.n0 = 2;
                    i1 = MayaForegroundService.i1(mayaForegroundService6, this);
                    if (i1 == enumC7579tT16) {
                        return enumC7579tT16;
                    }
                    interfaceC7329sT3 = interfaceC7329sT;
                    v412 = v4122;
                    if (!((Boolean) i1).booleanValue()) {
                        return C0589Fq2.a;
                    }
                    v41 = v412;
                    interfaceC7329sT2 = interfaceC7329sT3;
                    long j3 = MayaForegroundService.S6;
                    long currentTimeMillis = System.currentTimeMillis();
                    if (C4536hI0.w.r(this.p0.getApplicationContext()).s() && j3 > 0 && j3 - currentTimeMillis <= 86400000 && currentTimeMillis < j3) {
                        MayaForegroundService.j(this.p0, new C3278cH0(MayaForegroundService.S6));
                        return C0589Fq2.a;
                    }
                    ug1 = new UG1();
                    ug1.N = KX2.b(interfaceC7329sT2, null, new A21(this.p0, null), 3);
                    C5744m71 c5744m71 = C2586Yw0.a;
                    str = !C2586Yw0.a() ? "" : v41.a;
                    if (C2586Yw0.a()) {
                        InterfaceC5592lW interfaceC5592lW = (InterfaceC5592lW) ug1.N;
                        this.o0 = interfaceC7329sT2;
                        this.R = v41;
                        this.S = ug1;
                        this.T = str;
                        this.n0 = 3;
                        J = interfaceC5592lW.J(this);
                        if (J == enumC7579tT16) {
                            return enumC7579tT16;
                        }
                        abstractC5032jH0 = (AbstractC5032jH0) J;
                        if (!(!(abstractC5032jH0 instanceof ZG0) || (abstractC5032jH0 instanceof C4281gH0))) {
                            EnumC2202Ve0 a7 = C0493Es2.a(abstractC5032jH0);
                            boolean z15 = this.q0;
                            EnumC1274Mg0 d2 = DU2.d(this.p0.getApplicationContext());
                            if (!z15 && a7 == EnumC2202Ve0.U && d2 != EnumC1274Mg0.R) {
                                MayaForegroundService mayaForegroundService7 = this.p0;
                                this.o0 = interfaceC7329sT2;
                                this.R = v41;
                                this.S = ug1;
                                this.T = str;
                                this.U = abstractC5032jH0;
                                this.n0 = 4;
                                g = MayaForegroundService.g(12000L, this, mayaForegroundService7);
                                if (g == enumC7579tT16) {
                                    return enumC7579tT16;
                                }
                                InterfaceC7329sT interfaceC7329sT16 = interfaceC7329sT2;
                                ug12 = ug1;
                                interfaceC7329sT4 = interfaceC7329sT16;
                                longValue = ((Number) g).longValue();
                                if (!this.p0.i2) {
                                    return C0589Fq2.a;
                                }
                                if (longValue >= 0) {
                                    C4536hI0 r2 = C4536hI0.w.r(this.p0.getApplicationContext());
                                    if (r2.s()) {
                                        this.o0 = interfaceC7329sT4;
                                        this.R = v41;
                                        this.S = ug12;
                                        this.T = str;
                                        this.U = null;
                                        this.l0 = longValue;
                                        this.n0 = 5;
                                        q = r2.q(this);
                                        if (q == enumC7579tT16) {
                                            return enumC7579tT16;
                                        }
                                        interfaceC7329sT5 = interfaceC7329sT4;
                                        v413 = v41;
                                        j = longValue;
                                        str2 = (String) q;
                                        q13 q13Var = q13.Q;
                                        Context applicationContext = this.p0.getApplicationContext();
                                        this.o0 = interfaceC7329sT5;
                                        this.R = v413;
                                        this.S = ug12;
                                        this.T = str;
                                        interfaceC1974Sz0 = null;
                                        this.U = null;
                                        this.l0 = j;
                                        this.n0 = 6;
                                        f = q13Var.f(this, applicationContext, str2);
                                        if (f == enumC7579tT16) {
                                            return enumC7579tT16;
                                        }
                                        abstractC5032jH0 = (AbstractC5032jH0) f;
                                        NL nl = new NL(interfaceC1974Sz0);
                                        nl.h0(abstractC5032jH0);
                                        ug12.N = nl;
                                        long j4 = j;
                                        ug1 = ug12;
                                        v41 = v413;
                                        interfaceC7329sT2 = interfaceC7329sT5;
                                        longValue = j4;
                                        File file = W5.a;
                                        W5.c("LEASE start asked again online_after_ms=" + longValue + " ok=" + (!(abstractC5032jH0 instanceof ZG0) || (abstractC5032jH0 instanceof C4281gH0)));
                                    } else {
                                        str2 = "";
                                        interfaceC7329sT5 = interfaceC7329sT4;
                                        v413 = v41;
                                        j = longValue;
                                        q13 q13Var2 = q13.Q;
                                        Context applicationContext2 = this.p0.getApplicationContext();
                                        this.o0 = interfaceC7329sT5;
                                        this.R = v413;
                                        this.S = ug12;
                                        this.T = str;
                                        interfaceC1974Sz0 = null;
                                        this.U = null;
                                        this.l0 = j;
                                        this.n0 = 6;
                                        f = q13Var2.f(this, applicationContext2, str2);
                                        if (f == enumC7579tT16) {
                                        }
                                        abstractC5032jH0 = (AbstractC5032jH0) f;
                                        NL nl2 = new NL(interfaceC1974Sz0);
                                        nl2.h0(abstractC5032jH0);
                                        ug12.N = nl2;
                                        long j42 = j;
                                        ug1 = ug12;
                                        v41 = v413;
                                        interfaceC7329sT2 = interfaceC7329sT5;
                                        longValue = j42;
                                        File file2 = W5.a;
                                        if (abstractC5032jH0 instanceof ZG0) {
                                        }
                                        W5.c("LEASE start asked again online_after_ms=" + longValue + " ok=" + (!(abstractC5032jH0 instanceof ZG0) || (abstractC5032jH0 instanceof C4281gH0)));
                                    }
                                } else {
                                    UG1 ug125 = ug12;
                                    interfaceC7329sT2 = interfaceC7329sT4;
                                    ug1 = ug125;
                                    File file22 = W5.a;
                                    if (abstractC5032jH0 instanceof ZG0) {
                                    }
                                    W5.c("LEASE start asked again online_after_ms=" + longValue + " ok=" + (!(abstractC5032jH0 instanceof ZG0) || (abstractC5032jH0 instanceof C4281gH0)));
                                }
                            }
                        }
                        if (!(abstractC5032jH0 instanceof ZG0) || (abstractC5032jH0 instanceof C4281gH0)) {
                            EnumC2202Ve0 a8 = C0493Es2.a(abstractC5032jH0);
                            if (this.q0) {
                                switch (a8.ordinal()) {
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 6:
                                        break;
                                    case 4:
                                    case 5:
                                    case 7:
                                        MayaForegroundService.q(this.p0, a8);
                                        return C0589Fq2.a;
                                    default:
                                        throw new RuntimeException();
                                }
                            }
                            MayaForegroundService.j(this.p0, abstractC5032jH0);
                            return C0589Fq2.a;
                        }
                        LV a9 = AbstractC7349sY.a();
                        H21 h21 = new H21(this.q0, null);
                        this.o0 = interfaceC7329sT2;
                        this.R = v41;
                        this.S = ug1;
                        this.T = str;
                        this.U = null;
                        this.n0 = 7;
                        h = KX2.h(a9, h21, this);
                        if (h == enumC7579tT16) {
                            return enumC7579tT16;
                        }
                        MayaForegroundService mayaForegroundService8 = this.p0;
                        this.o0 = interfaceC7329sT2;
                        this.R = v41;
                        this.S = ug1;
                        this.T = str;
                        this.n0 = 8;
                        W = MayaForegroundService.W(mayaForegroundService8, (AbstractC2482Xw0) h, this);
                        if (W == enumC7579tT16) {
                            return enumC7579tT16;
                        }
                        C1727Qp1 c1727Qp12 = (C1727Qp1) W;
                        abstractC2482Xw0 = (AbstractC2482Xw0) c1727Qp12.N;
                        boolean booleanValue = ((Boolean) c1727Qp12.O).booleanValue();
                        if (abstractC2482Xw0 instanceof C2378Ww0) {
                            str = ((C2378Ww0) abstractC2482Xw0).a;
                        } else if (abstractC2482Xw0 instanceof C2274Vw0) {
                            C2274Vw0 c2274Vw0 = (C2274Vw0) abstractC2482Xw0;
                            if (TX2.b(c2274Vw0.a, "MX-7743") && booleanValue) {
                                this.p0.F2(new QC(true, "[error] Tumhari Gemini key abhi server tak nahi pahunchi (network slow lag raha hai). Thodi der me Talk dobara dabao — key dobara daalne ki zaroorat nahi."));
                            } else if (TX2.b(c2274Vw0.a, "MX-7743")) {
                                this.p0.F2(new QC(true, "[error] Gemini API key nahi mili — Settings → Personal → Gemini API key me daalo."));
                            } else {
                                if (TX2.b(c2274Vw0.b, "quota_exhausted")) {
                                    MayaForegroundService.j(this.p0, new C3278cH0(0L));
                                    return C0589Fq2.a;
                                }
                                if (TX2.b(c2274Vw0.b, "trial_off")) {
                                    MayaForegroundService.j(this.p0, new C4030fH0("Free trial abhi band hai. License lene par unlimited baat ho sakti hai."));
                                    return C0589Fq2.a;
                                }
                                if (TX2.b(c2274Vw0.b, "banned")) {
                                    MayaForegroundService.j(this.p0, new C2777aH0("Is device par Maya band kar di gayi hai. getmaya.online/contact par baat karo."));
                                    return C0589Fq2.a;
                                }
                                MayaForegroundService mayaForegroundService9 = this.p0;
                                String k1 = MayaForegroundService.k1(mayaForegroundService9, c2274Vw0);
                                if (k1 == null) {
                                    k1 = AbstractC1815Rl1.g("[error] Abhi baat shuru nahi ho paa rahi 🥺 Internet check karke dobara try karo. (", c2274Vw0.a, ")");
                                }
                                mayaForegroundService9.F2(new QC(true, k1));
                            }
                            File file3 = W5.a;
                            String str108 = c2274Vw0.a;
                            String str109 = c2274Vw0.b;
                            if (str109.length() == 0) {
                                str109 = "-";
                            }
                            W5.c("VOICE GATE denied code=" + str108 + " err=" + ((Object) str109));
                            MayaForegroundService.w(this.p0, "voice-gate");
                            return C0589Fq2.a;
                        }
                    }
                    if (!AbstractC2396Xa2.p(str) && AbstractC2396Xa2.p(v41.a)) {
                        this.p0.F2(new QC(true, "[error] Gemini API key nahi mili — Settings → Personal → Gemini API key me daalo."));
                        C3160bo0 c3160bo0 = MayaForegroundService.p5;
                        C3160bo0.u(this.p0.getApplicationContext());
                        MayaForegroundService.w(this.p0, "no-key");
                        return C0589Fq2.a;
                    }
                    C3160bo0 c3160bo02 = MayaForegroundService.p5;
                    C3160bo0.f();
                    Map map = GD1.a;
                    if (!(!GD1.a.isEmpty())) {
                        C4536hI0 r3 = C4536hI0.w.r(this.p0.getApplicationContext());
                        this.o0 = interfaceC7329sT2;
                        this.R = v41;
                        this.S = ug1;
                        this.T = str;
                        this.n0 = 9;
                        l = r3.l(2500L, this);
                        if (l == enumC7579tT16) {
                            return enumC7579tT16;
                        }
                        Map map2 = GD1.a;
                        if (!(!GD1.a.isEmpty())) {
                            this.p0.F2(new QC(true, "[error] Maya's setup hasn't finished downloading yet. Connect to the internet once and open the app again."));
                            MayaForegroundService.w(this.p0, "prompt-not-ready");
                            return C0589Fq2.a;
                        }
                    }
                    C4536hI0 r4 = C4536hI0.w.r(this.p0.getApplicationContext());
                    this.o0 = interfaceC7329sT2;
                    this.R = v41;
                    this.S = ug1;
                    this.T = str;
                    this.n0 = 10;
                    n = r4.n(this);
                    if (n == enumC7579tT16) {
                        return enumC7579tT16;
                    }
                    if (((Boolean) n).booleanValue()) {
                        this.p0.F2(new QC(true, "[error] Maya's setup hasn't finished downloading yet. Connect to the internet once and open the app again."));
                        MayaForegroundService.w(this.p0, "tools-not-ready");
                        return C0589Fq2.a;
                    }
                    this.p0.I2 = v41.a;
                    int i3 = AbstractC3481d50.a;
                    if (!this.q0) {
                        LV a10 = AbstractC7349sY.a();
                        C3971f21 c3971f21 = new C3971f21(this.p0, null);
                        this.o0 = interfaceC7329sT2;
                        this.R = v41;
                        this.S = ug1;
                        this.T = str;
                        this.n0 = 11;
                        if (KX2.h(a10, c3971f21, this) == enumC7579tT16) {
                            return enumC7579tT16;
                        }
                        MayaForegroundService mayaForegroundService10 = this.p0;
                        C0555Fi0 c0555Fi0 = EnumC0392Dt1.O;
                        String str110 = v41.n;
                        c0555Fi0.getClass();
                        mayaForegroundService10.J2 = C0555Fi0.j(str110);
                        this.p0.M2 = false;
                    }
                    MayaForegroundService.I6.i(this.p0.J2);
                    str3 = !this.p0.M2 ? v41.d : this.p0.R2;
                    this.p0.O2 = v41.d;
                    mayaForegroundService = this.p0;
                    if (mayaForegroundService.M2) {
                        UU1 uu1 = IW1.g;
                        EnumC0392Dt1 enumC0392Dt1 = this.p0.J2;
                        uu1.getClass();
                        j2 = UU1.j(v41, enumC0392Dt1);
                    } else {
                        j2 = v41.d;
                    }
                    mayaForegroundService.Q2 = j2;
                    MayaForegroundService mayaForegroundService11 = this.p0;
                    if (str3 != null) {
                        UU1 uu12 = IW1.g;
                        EnumC0392Dt1 enumC0392Dt12 = mayaForegroundService11.J2;
                        uu12.getClass();
                        str4 = UU1.j(v41, enumC0392Dt12);
                    } else {
                        str4 = str3;
                    }
                    mayaForegroundService11.P2 = str4;
                    EnumC0392Dt1 enumC0392Dt13 = this.p0.J2;
                    String str111 = this.p0.P2;
                    boolean z16 = this.p0.M2;
                    Objects.toString(enumC0392Dt13);
                    Context applicationContext3 = this.p0.getApplicationContext();
                    Z71 l3 = Z71.r.l(applicationContext3);
                    this.p0.V0 = l3;
                    this.p0.q1 = TO0.h.l(applicationContext3);
                    f2 = AbstractC4088fV2.f(applicationContext3);
                    MayaForegroundService mayaForegroundService12 = this.p0;
                    mayaForegroundService12.D0 = false;
                    mayaForegroundService12.F0 = 0 * 60000;
                    if (((C1825Ro) f2.c).a) {
                        File file4 = W5.a;
                        W5.c(f2.d());
                    }
                    LL0 ll02 = new LL0(applicationContext3);
                    la2 = new LA2(ll02);
                    x62 = this.p0.F2;
                    if (x62 == null) {
                        x62 = new X62(applicationContext3, ll02);
                        this.p0.F2 = x62;
                    }
                    AtomicReference atomicReference16 = new AtomicReference("");
                    str5 = "PRICING plan live=";
                    KX2.d(interfaceC7329sT2, null, 0, new C5974n21(atomicReference16, this.p0, ll02, la2, null), 3);
                    MayaForegroundService mayaForegroundService13 = this.p0;
                    HashMap hashMap = YQ1.b;
                    mayaForegroundService13.J1 = C5435kt0.n(v41.D, v41.E, v41.F, v41.G);
                    C0066Aq.g.v(applicationContext3).c(v41.e());
                    C1742Qt0 c1742Qt02 = new C1742Qt0(applicationContext3, IW1.g.d(applicationContext3).d(), v41.a);
                    C9114zb2 c9114zb22 = new C9114zb2(new C6819qQ0(applicationContext3, 12), new C6819qQ0(applicationContext3, 13), new C6819qQ0(applicationContext3, 14));
                    l3.r(new C6224o21(c9114zb22, null, 0));
                    this.p0.R3 = new C6224o21(c9114zb22, null, 1);
                    G81.o.m(applicationContext3).n(new LW0(this.p0, 25));
                    boolean z17 = v41.v;
                    i2 = !C4536hI0.w.r(this.p0.getApplicationContext()).s() ? 0 : 10;
                    l3.k = z17;
                    l3.l = false;
                    if (i2 < 0) {
                        i2 = 0;
                    }
                    l3.o = i2;
                    LV a11 = AbstractC7349sY.a();
                    C8473x21 c8473x21 = new C8473x21(applicationContext3, null);
                    this.o0 = interfaceC7329sT2;
                    this.R = v41;
                    this.S = ug1;
                    this.T = str;
                    this.U = str3;
                    this.V = applicationContext3;
                    this.W = l3;
                    this.X = ll02;
                    this.Y = la2;
                    this.Z = x62;
                    this.a0 = atomicReference16;
                    this.b0 = c1742Qt02;
                    this.c0 = c9114zb22;
                    String str112 = str;
                    this.n0 = 12;
                    h2 = KX2.h(a11, c8473x21, this);
                    enumC7579tT = enumC7579tT16;
                    if (h2 != enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC7329sT6 = interfaceC7329sT2;
                    z71 = l3;
                    c1742Qt0 = c1742Qt02;
                    ug13 = ug1;
                    str6 = str3;
                    atomicReference = atomicReference16;
                    context = applicationContext3;
                    x622 = x62;
                    str7 = str112;
                    V41 v4123 = v41;
                    c9114zb2 = c9114zb22;
                    ll0 = ll02;
                    v414 = v4123;
                    AbstractC0931Iy0.a(context);
                    r = C4536hI0.w.r(context);
                    try {
                        this.o0 = interfaceC7329sT6;
                        this.R = v414;
                        this.S = ug13;
                        this.T = str7;
                        this.U = str6;
                        this.V = context;
                        this.W = z71;
                        this.X = ll0;
                        this.Y = la2;
                        this.Z = x622;
                        this.a0 = atomicReference;
                        this.b0 = c1742Qt0;
                        this.c0 = c9114zb2;
                        this.d0 = r;
                        InterfaceC7329sT interfaceC7329sT17 = interfaceC7329sT6;
                        try {
                            this.n0 = 13;
                            if (r.H(this) == enumC7579tT) {
                                return enumC7579tT;
                            }
                        } catch (Throwable unused) {
                        }
                        interfaceC7329sT6 = interfaceC7329sT17;
                    } catch (Throwable unused2) {
                    }
                    ug14 = ug13;
                    str8 = str7;
                    z712 = z71;
                    atomicReference2 = atomicReference;
                    LL0 ll03 = ll0;
                    InterfaceC7329sT interfaceC7329sT18 = interfaceC7329sT6;
                    str9 = str6;
                    c4536hI0 = r;
                    LA2 la22 = la2;
                    context2 = context;
                    C9114zb2 c9114zb23 = c9114zb2;
                    v415 = v414;
                    KX2.b(interfaceC7329sT18, null, new B21(c4536hI0, null), 3);
                    YE ye = new YE(c4536hI0, null, 4);
                    C2172Uw2 c2172Uw2 = C2172Uw2.a;
                    C2172Uw2.y(context2);
                    C2172Uw2.E();
                    C2172Uw2.W(new C6343oW0(this.p0, 26));
                    r72 = this.p0.S1;
                    if (r72 != null) {
                        r72.d();
                    }
                    EnumC7579tT enumC7579tT17 = enumC7579tT;
                    R72 r722 = new R72(context2, new C6343oW0(this.p0, 27));
                    r722.e();
                    C1825Ro c1825Ro = (C1825Ro) AbstractC4088fV2.f(context2).c;
                    r722.r = c1825Ro.a || c1825Ro.d;
                    this.p0.S1 = r722;
                    C7939uu1 c7939uu1 = new C7939uu1(context2);
                    C5269kD2 c5269kD2 = new C5269kD2(context2, c9114zb23);
                    C2076Ty2 c2076Ty2 = new C2076Ty2(context2);
                    c5843mW0 = this.p0.m3;
                    U5 u5 = new U5(c5843mW0, (byte) 0, (byte) 0);
                    C7397sk c7397sk = new C7397sk(context2);
                    MJ1 mj1 = new MJ1(context2);
                    WB wb = new WB(context2, c9114zb23);
                    YG2 yg2 = new YG2(context2);
                    C8841yW c8841yW = new C8841yW(context2, 3);
                    U5 u52 = new U5(this.p0.H4);
                    c5843mW02 = this.p0.I4;
                    U5 u53 = new U5(c5843mW02, (byte) 0);
                    AX ax = new AX(context2, this.p0.E4);
                    C4380gg c4380gg = new C4380gg(context2);
                    C6069nQ0 c6069nQ0 = new C6069nQ0(z712, this.p0.getApplicationContext(), this.p0.R3);
                    HD2 hd2 = new HD2(context2);
                    U5 u54 = new U5(CM1.e.s(context2));
                    C0448Eh1 c0448Eh1 = new C0448Eh1(context2);
                    P42 p42 = new P42(context2, 4);
                    MayaForegroundService mayaForegroundService14 = this.p0;
                    C6544pK c6544pK = new C6544pK(context2, mayaForegroundService14.R4, z712, mayaForegroundService14.L4);
                    U5 u55 = new U5(context2);
                    ww0 = this.p0.L3;
                    U5 u56 = new U5(ww0, (short) 0);
                    GF gf = new GF(context2);
                    C3251cA1 c3251cA1 = new C3251cA1(context2);
                    P42 p422 = new P42(context2, 0);
                    MO0 mo0 = new MO0(context2);
                    KB kb = new KB(context2);
                    C8103vZ c8103vZ = new C8103vZ(context2, v415.a);
                    C8841yW c8841yW2 = new C8841yW(context2, 2);
                    P42 p423 = new P42(context2, 5);
                    C8841yW c8841yW3 = new C8841yW(context2, 5);
                    P42 p424 = new P42(context2, 1);
                    DO1 do1 = new DO1(context2);
                    WB wb2 = new WB(v415.f(), v415.l);
                    UQ0 uq0 = new UQ0();
                    WB wb3 = new WB(context2, new LW0(this.p0, 26));
                    ww02 = this.p0.U4;
                    U5 u57 = new U5(ww02, 0);
                    C8453wy c8453wy = new C8453wy(this.p0.k4);
                    U5 u58 = new U5(this.p0.F4);
                    U5 u59 = new U5(this.p0.n4, (short) 0);
                    WB wb4 = new WB(context2, this.p0.E4);
                    C2676Zs2 c2676Zs2 = new C2676Zs2(context2);
                    P42 p425 = new P42(context2, 10);
                    yq1 = this.p0.J1;
                    JB2 jb2 = new JB2(context2, yq1);
                    C3256cB2 c3256cB2 = new C3256cB2(context2);
                    W52 w52 = new W52(context2);
                    C1438Nv0 c1438Nv0 = new C1438Nv0(context2, c1742Qt0);
                    yq12 = this.p0.J1;
                    C8841yW c8841yW4 = new C8841yW(c9114zb23, yq12);
                    c5843mW03 = this.p0.G3;
                    U5 u510 = new U5(c5843mW03, (byte) 0, false);
                    c5843mW04 = this.p0.N4;
                    U5 u511 = new U5(c5843mW04, 0);
                    ww03 = this.p0.T4;
                    U5 u512 = new U5(ww03, (char) 0);
                    C8841yW c8841yW5 = new C8841yW(v415.a(), v415.c());
                    C5494l71 c5494l71 = new C5494l71(context2);
                    C5372kd1 c5372kd1 = new C5372kd1(context2);
                    P42 p426 = new P42(context2, 8);
                    P42 p427 = new P42(context2, 9);
                    C6069nQ0 c6069nQ02 = new C6069nQ0(context2, ll03, v415.b());
                    c5843mW05 = this.p0.M3;
                    M02 m02 = new M02(c5843mW05);
                    U5 u513 = new U5((C4506hA2) this.p0.X4.getValue());
                    c5843mW06 = this.p0.Q3;
                    U5 u514 = new U5(c5843mW06, (char) 0);
                    U5 u515 = new U5(this.p0.z3, (byte) 0);
                    C0285Cs2 c0285Cs2 = new C0285Cs2(context2);
                    C3725e32 c3725e32 = new C3725e32(context2);
                    WO0 wo0 = new WO0(this.p0.J4);
                    E02 e02 = new E02(context2, new C3362cc0(this.p0, null, 3));
                    c5843mW07 = this.p0.K4;
                    U5 u516 = new U5(c5843mW07);
                    U5 u517 = new U5(this.p0.L4);
                    ww04 = this.p0.b5;
                    DO1 do12 = new DO1(ww04);
                    C3236c62 c3236c62 = new C3236c62(context2, 1);
                    C0733Ha2 c0733Ha2 = new C0733Ha2(context2, c1742Qt0);
                    C3236c62 c3236c622 = new C3236c62(context2, 0);
                    C6077nS0 c6077nS0 = new C6077nS0(this.p0.V4, context2);
                    C6069nQ0 c6069nQ03 = new C6069nQ0(this.p0.V4, context2);
                    BG0 bg0 = new BG0(this.p0.V4, context2);
                    C6649pk0 c6649pk0 = new C6649pk0(this.p0.V4, context2);
                    PI1 pi1 = new PI1(context2);
                    C8841yW c8841yW6 = new C8841yW(context2, x622);
                    P42 p428 = new P42(context2, 3);
                    C8841yW c8841yW7 = new C8841yW(context2, new LW0(this.p0, 27));
                    P42 p429 = new P42(context2, 7);
                    P42 p4210 = new P42(context2, 6);
                    C51 c51 = new C51(context2, new LW0(this.p0, 28));
                    C4907im1 c4907im1 = new C4907im1(context2);
                    WB wb5 = new WB(context2, new LW0(this.p0, 29), new G21(this.p0, 0));
                    c5843mW08 = this.p0.r3;
                    c0157Bm2 = new C0157Bm2(TK.m(c7939uu1, c5269kD2, c2076Ty2, u5, c7397sk, mj1, wb, yg2, c8841yW, u52, u53, ax, c4380gg, c6069nQ0, hd2, u54, c0448Eh1, p42, c6544pK, u55, u56, gf, c3251cA1, p422, mo0, kb, c8103vZ, c8841yW2, p423, c8841yW3, p424, do1, wb2, uq0, wb3, u57, c8453wy, u58, u59, wb4, c2676Zs2, p425, ll03, la22, jb2, c3256cB2, w52, c1438Nv0, c8841yW4, u510, u511, u512, c8841yW5, c5494l71, c5372kd1, p426, p427, c6069nQ02, m02, u513, u514, u515, c0285Cs2, c3725e32, wo0, e02, u516, u517, do12, c3236c62, c0733Ha2, c3236c622, c6077nS0, c6069nQ03, bg0, c6649pk0, pi1, c8841yW6, p428, c8841yW7, p429, p4210, c51, c4907im1, wb5, new C7452sx2(c5843mW08, context2), new C0145Bj2(context2), new P42(context2, 2), new C1282Mi0(context2), new C0451Ei0(context2, c9114zb23), new C0035Ai0(context2), new C6145nj0(context2, c9114zb23), new C0760Hh1(context2), new C0029Ag2(context2), new C6469p10(context2), new C5909mm2(context2), new C6895qj0(context2), new TI0(context2)), ye, new WB0(c4536hI0, null, 1), new WB0(context2, null, 2), new C6819qQ0(context2, 15), new Q7(context2, 9), new Q7(context2, 10));
                    i21 = this;
                    i21.p0.r1 = c0157Bm2;
                    try {
                        C3534dI1.X.v(i21.p0.getApplicationContext()).y = c0157Bm2;
                    } catch (Throwable unused3) {
                    }
                    File file5 = W5.a;
                    W5.b(i21.p0.getApplicationContext());
                    String k = B02.g.i(i21.p0.getApplicationContext()).k();
                    s5 = i21.p0.C1;
                    if (s5 != null) {
                        z = true;
                        break;
                    } else {
                        z = true;
                    }
                    c9109za1 = i21.p0.D1;
                    if ((c9109za1 != null || c9109za1.k() != z) && (((c4796iK1 = i21.p0.E1) == null || c4796iK1.e() != z) && (((op1 = i21.p0.F1) == null || op1.e() != z) && (((dh2 = i21.p0.I1) == null || dh2.h() != z) && (((c5166jo2 = i21.p0.H1) == null || c5166jo2.f() != z) && ((c6323oR0 = i21.p0.M1) == null || c6323oR0.j() != z)))))) {
                        s52 = i21.p0.C1;
                        if (s52 != null) {
                            s52.e();
                        }
                        c9109za12 = i21.p0.D1;
                        if (c9109za12 != null) {
                            c9109za12.f();
                        }
                        c4796iK12 = i21.p0.E1;
                        if (c4796iK12 != null) {
                            F82 f82 = c4796iK12.h;
                            if (f82 != null) {
                                f82.g(null);
                            }
                            c4796iK12.h = null;
                            String str113 = c4796iK12.i;
                            if (str113 != null) {
                                c4796iK12.d.d(str113, "cancelled", "User ne cancel kiya.");
                            }
                            c4796iK12.i = null;
                        }
                        op12 = i21.p0.F1;
                        if (op12 != null) {
                            op12.c();
                        }
                        dh3 = i21.p0.I1;
                        if (dh3 != null) {
                            dh3.d();
                        }
                        c5166jo22 = i21.p0.H1;
                        if (c5166jo22 != null) {
                            F82 f822 = c5166jo22.j;
                            if (f822 != null) {
                                f822.g(null);
                            }
                            c5166jo22.j = null;
                            String str114 = c5166jo22.k;
                            if (str114 != null) {
                                c5166jo22.d.e(str114, "cancelled", "User ne cancel kiya.");
                            }
                            c5166jo22.k = null;
                        }
                        c6323oR02 = i21.p0.M1;
                        if (c6323oR02 != null) {
                            c6323oR02.f();
                        }
                        mayaForegroundService2 = i21.p0;
                        M92 m922 = MayaForegroundService.p6;
                        T5 t5 = (T5) m922.getValue();
                        str23 = t5 != null ? t5.a : null;
                        if (str23 == null) {
                            str23 = "";
                        }
                        if (!MayaForegroundService.a0(mayaForegroundService2, str23)) {
                            m922.i(null);
                        }
                        i21.p0.Q1 = c9114zb23;
                        MayaForegroundService mayaForegroundService15 = i21.p0;
                        as2 = i21.p0.N;
                        MayaForegroundService mayaForegroundService16 = i21.p0;
                        ug15 = ug14;
                        c4536hI02 = c4536hI0;
                        str10 = str8;
                        v416 = v415;
                        str11 = str9;
                        mayaForegroundService15.C1 = new S5(as2, c0157Bm2, c9114zb23, new LW0(mayaForegroundService16, 21), k, new C6343oW0(mayaForegroundService16, 16), new KW0(mayaForegroundService16, 2));
                        MayaForegroundService mayaForegroundService17 = i21.p0;
                        as3 = i21.p0.N;
                        C0628Ga1 m = C0628Ga1.i.m(i21.p0.getApplicationContext());
                        MayaForegroundService mayaForegroundService18 = i21.p0;
                        z713 = z712;
                        mayaForegroundService17.D1 = new C9109za1(as3, c0157Bm2, c9114zb23, m, new LW0(mayaForegroundService18, 22), k, DC1.f.o(mayaForegroundService18.getApplicationContext()), new C6343oW0(i21.p0, 17));
                        MayaForegroundService mayaForegroundService19 = i21.p0;
                        as4 = mayaForegroundService19.N;
                        yq13 = i21.p0.J1;
                        C0628Ga1 p = C0628Ga1.k.p(i21.p0.getApplicationContext());
                        C2969b21 c2969b21 = new C2969b21(c0157Bm2, null);
                        MayaForegroundService mayaForegroundService20 = i21.p0;
                        mayaForegroundService19.E1 = new C4796iK1(as4, c9114zb23, yq13, p, c2969b21, new C6343oW0(mayaForegroundService20, 18), new I11(mayaForegroundService20, 1));
                        MayaForegroundService mayaForegroundService21 = i21.p0;
                        as5 = mayaForegroundService21.N;
                        yq14 = i21.p0.J1;
                        C3219c21 c3219c21 = new C3219c21(c0157Bm2, null);
                        MayaForegroundService mayaForegroundService22 = i21.p0;
                        atomicReference3 = atomicReference2;
                        mayaForegroundService21.F1 = new OP1(as5, c9114zb23, yq14, c3219c21, new LW0(mayaForegroundService22, 23), new C3362cc0(mayaForegroundService22, null, 2), new C6343oW0(i21.p0, 19), new C6343oW0(i21.p0, 20), new I11(i21.p0, 2));
                        MayaForegroundService mayaForegroundService23 = i21.p0;
                        Context applicationContext4 = mayaForegroundService23.getApplicationContext();
                        as6 = i21.p0.N;
                        JK jk = new JK(i21.p0.getApplicationContext());
                        yq15 = i21.p0.J1;
                        C3470d21 c3470d21 = new C3470d21(c0157Bm2, null);
                        C3720e21 c3720e21 = new C3720e21(c0157Bm2, null);
                        I11 i11 = new I11(i21.p0, 3);
                        Context applicationContext5 = applicationContext4.getApplicationContext();
                        mayaForegroundService23.I1 = new DH(as6, c9114zb23, jk, yq15, c3470d21, c3720e21, new E0(applicationContext5, 12), C6536pI.b.w(applicationContext5), i11);
                        MayaForegroundService mayaForegroundService24 = i21.p0;
                        as7 = i21.p0.N;
                        yq16 = i21.p0.J1;
                        mayaForegroundService24.H1 = new C5166jo2(as7, c9114zb23, yq16, C2344Wn2.i.o(i21.p0.getApplicationContext()), IQ0.k.j(i21.p0.getApplicationContext()), new C4222g21(c0157Bm2, null), new C6343oW0(i21.p0, 21), new I11(i21.p0, 4));
                        MayaForegroundService mayaForegroundService25 = i21.p0;
                        as8 = i21.p0.N;
                        C1221Lt C = C1221Lt.i.C(i21.p0.getApplicationContext());
                        C3572dS s2 = C3572dS.h.s(i21.p0.getApplicationContext());
                        C7822uR0 k2 = C7822uR0.i.k(i21.p0.getApplicationContext());
                        yq17 = i21.p0.J1;
                        c0157Bm22 = c0157Bm2;
                        context3 = context2;
                        mayaForegroundService25.M1 = new C6323oR0(as8, c9114zb23, C, s2, k2, yq17, C5671lp2.g.y(i21.p0.getApplicationContext()), new C4724i21(i21.p0, null), new C6343oW0(i21.p0, 22), new C6343oW0(i21.p0, 23));
                        if (i21.p0.t1) {
                            n2 = "";
                        } else {
                            MayaForegroundService mayaForegroundService26 = i21.p0;
                            synchronized (mayaForegroundService26.x1) {
                                q0 = SK.q0(mayaForegroundService26.x1);
                            }
                            i21.p0.G2();
                            MayaForegroundService mayaForegroundService27 = i21.p0;
                            mayaForegroundService27.e3 = MayaForegroundService.r2("serviceTrainingResume", AbstractC4068fQ2.i("name", mayaForegroundService27.u1), AbstractC4068fQ2.i("steps", String.valueOf(q0.size())));
                            MayaForegroundService.o2("session start with active training '" + i21.p0.u1 + "' (" + q0.size() + " steps)");
                            MayaForegroundService mayaForegroundService28 = i21.p0;
                            n2 = MayaForegroundService.n(mayaForegroundService28, mayaForegroundService28.u1, q0);
                        }
                        str12 = n2;
                        if (!i21.q0 && ((dh = i21.p0.I1) == null || !dh.h())) {
                            as = i21.p0.N;
                            KX2.d(as, null, 0, new C5224k21(i21.p0, null), 3);
                        }
                        l2 = (i21.q0 || i21.r0) ? "" : MayaForegroundService.l(i21.p0, v416.h);
                        if (!i21.q0) {
                            MayaForegroundService.s0(i21.p0);
                        }
                        if (!i21.q0) {
                            c0267Co0 = i21.p0.M4;
                            c0267Co0.a();
                        }
                        s = c4536hI02.s();
                        if (i21.r0) {
                            try {
                                ArrayList F = C4526hF2.W.n(context3).F();
                                Map map3 = AbstractC9182zs2.a;
                                a = PT2.c(AbstractC9182zs2.b(v416.h), F);
                            } catch (Throwable th) {
                                a = LX2.a(th);
                            }
                            if (SK1.b(a)) {
                                a = "";
                            }
                            str13 = (String) a;
                        } else {
                            str13 = "";
                        }
                        str14 = str13;
                        if (!i21.r0) {
                            c0157Bm24 = c0157Bm22;
                            context5 = context3;
                            z2 = s;
                            str17 = l2;
                            str18 = str12;
                            v418 = v416;
                            enumC7579tT3 = enumC7579tT17;
                            interfaceC7329sT8 = interfaceC7329sT18;
                            c4536hI04 = c4536hI02;
                            ug17 = ug15;
                            str19 = str10;
                            str20 = str11;
                            z715 = z713;
                            atomicReference5 = atomicReference3;
                            str21 = str14;
                            str22 = null;
                            as9 = i21.p0.N;
                            str24 = str22;
                            str25 = str21;
                            str26 = str17;
                            str27 = str18;
                            KX2.d(as9, AbstractC7349sY.a(), 0, new C5474l21(context5, null), 2);
                            try {
                                LV a12 = AbstractC7349sY.a();
                                C8723y21 c8723y21 = new C8723y21(context5, v418, null);
                                i21.o0 = interfaceC7329sT8;
                                i21.R = v418;
                                try {
                                    i21.S = ug17;
                                    i21.T = str19;
                                    i21.U = str20;
                                    i21.V = context5;
                                    i21.W = z715;
                                    i21.X = atomicReference5;
                                    i21.Y = c4536hI04;
                                    i21.Z = c0157Bm24;
                                    str30 = str27;
                                } catch (Throwable th2) {
                                    th = th2;
                                    str28 = str25;
                                    str29 = str26;
                                    str30 = str27;
                                }
                                try {
                                    i21.a0 = str30;
                                    str29 = str26;
                                    try {
                                        i21.b0 = str29;
                                        str28 = str25;
                                        try {
                                            i21.c0 = str28;
                                            interfaceC7329sT9 = interfaceC7329sT8;
                                            try {
                                                i21.d0 = str24;
                                                str24 = str24;
                                                z3 = z2;
                                                try {
                                                    i21.m0 = z3;
                                                    z2 = z3;
                                                    try {
                                                        i21.n0 = 15;
                                                        h4 = KX2.h(a12, c8723y21, i21);
                                                        enumC7579tT4 = enumC7579tT3;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        enumC7579tT4 = enumC7579tT3;
                                                        String str115 = str24;
                                                        v419 = v418;
                                                        str31 = str115;
                                                        String str116 = str28;
                                                        str32 = str30;
                                                        str33 = str116;
                                                        a2 = LX2.a(th);
                                                        ug18 = ug17;
                                                        enumC7579tT5 = enumC7579tT4;
                                                        v4110 = v419;
                                                        interfaceC7329sT10 = interfaceC7329sT9;
                                                        String str117 = str33;
                                                        String str118 = str31;
                                                        str35 = str20;
                                                        context6 = context5;
                                                        z716 = z715;
                                                        atomicReference6 = atomicReference5;
                                                        c4536hI05 = c4536hI04;
                                                        c0157Bm25 = c0157Bm24;
                                                        str36 = str32;
                                                        str37 = str29;
                                                        str38 = str117;
                                                        if (SK1.b(a2)) {
                                                        }
                                                        str39 = str118;
                                                        String str119 = (String) a2;
                                                        MayaForegroundService mayaForegroundService29 = i21.p0;
                                                        str40 = str119;
                                                        try {
                                                            LV a13 = AbstractC7349sY.a();
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                        }
                                                        try {
                                                            C5724m21 c5724m21 = new C5724m21(mayaForegroundService29, c4536hI05, v4110, null);
                                                            i21.o0 = interfaceC7329sT10;
                                                            i21.R = v4110;
                                                            try {
                                                                i21.S = ug18;
                                                                i21.T = str19;
                                                                i21.U = str35;
                                                                i21.V = context6;
                                                                i21.W = z716;
                                                                i21.X = atomicReference6;
                                                                i21.Y = c4536hI05;
                                                                i21.Z = c0157Bm25;
                                                                i21.a0 = str36;
                                                                i21.b0 = str37;
                                                                str38 = str38;
                                                                i21.c0 = str38;
                                                                ug19 = ug18;
                                                                try {
                                                                    i21.d0 = str39;
                                                                    str39 = str39;
                                                                    try {
                                                                        i21.e0 = str40;
                                                                        str40 = str40;
                                                                        z4 = z2;
                                                                        try {
                                                                            i21.m0 = z4;
                                                                            z2 = z4;
                                                                            try {
                                                                                i21.n0 = 16;
                                                                                h5 = KX2.h(a13, c5724m21, i21);
                                                                                enumC7579tT6 = enumC7579tT5;
                                                                                if (h5 != enumC7579tT6) {
                                                                                }
                                                                            } catch (Throwable th5) {
                                                                                th = th5;
                                                                                enumC7579tT6 = enumC7579tT5;
                                                                                interfaceC7329sT11 = interfaceC7329sT10;
                                                                                str41 = str39;
                                                                                v4111 = v4110;
                                                                                str42 = str19;
                                                                                str43 = str35;
                                                                                str44 = str40;
                                                                                a3 = LX2.a(th);
                                                                                enumC7579tT7 = enumC7579tT6;
                                                                                str45 = str43;
                                                                                z5 = z2;
                                                                                ug111 = ug19;
                                                                                str46 = str44;
                                                                                c0157Bm26 = c0157Bm25;
                                                                                c4536hI06 = c4536hI05;
                                                                                v4112 = v4111;
                                                                                str47 = str41;
                                                                                interfaceC7329sT12 = interfaceC7329sT11;
                                                                                atomicReference7 = atomicReference6;
                                                                                str48 = str38;
                                                                                z717 = z716;
                                                                                str49 = str37;
                                                                                context7 = context6;
                                                                                str50 = str36;
                                                                                C1727Qp1 i4 = AbstractC4068fQ2.i("", M30.N);
                                                                                if (SK1.b(a3)) {
                                                                                }
                                                                                C1727Qp1 c1727Qp13 = (C1727Qp1) a3;
                                                                                str51 = (String) c1727Qp13.a();
                                                                                set = (Set) c1727Qp13.b();
                                                                                c7294sK0 = C7294sK0.j0;
                                                                                try {
                                                                                    IW1 d3 = IW1.g.d(i21.p0.getApplicationContext());
                                                                                    i21.o0 = interfaceC7329sT12;
                                                                                    i21.R = v4112;
                                                                                    try {
                                                                                        i21.S = ug111;
                                                                                        i21.T = str42;
                                                                                        i21.U = str45;
                                                                                        i21.V = context7;
                                                                                        i21.W = z717;
                                                                                        i21.X = atomicReference7;
                                                                                        i21.Y = c4536hI06;
                                                                                        i21.Z = c0157Bm26;
                                                                                        i21.a0 = str50;
                                                                                        i21.b0 = str49;
                                                                                        str52 = str48;
                                                                                        try {
                                                                                            i21.c0 = str52;
                                                                                            str53 = str45;
                                                                                            try {
                                                                                                i21.d0 = str47;
                                                                                                str47 = str47;
                                                                                                try {
                                                                                                    i21.e0 = str46;
                                                                                                    try {
                                                                                                        i21.f0 = str51;
                                                                                                        str46 = str46;
                                                                                                        try {
                                                                                                            i21.g0 = set;
                                                                                                            set = set;
                                                                                                            try {
                                                                                                                i21.h0 = c7294sK0;
                                                                                                                i21.i0 = interfaceC7329sT12;
                                                                                                                c7294sK0 = c7294sK0;
                                                                                                                z7 = z5;
                                                                                                                try {
                                                                                                                    i21.m0 = z7;
                                                                                                                    z5 = z7;
                                                                                                                    try {
                                                                                                                        i21.n0 = 17;
                                                                                                                        B = d3.B(i21);
                                                                                                                        enumC7579tT9 = enumC7579tT7;
                                                                                                                        if (B != enumC7579tT9) {
                                                                                                                        }
                                                                                                                    } catch (Throwable th6) {
                                                                                                                        th = th6;
                                                                                                                        enumC7579tT8 = enumC7579tT7;
                                                                                                                        ug112 = ug111;
                                                                                                                        v4113 = v4112;
                                                                                                                        z6 = z5;
                                                                                                                        str54 = str46;
                                                                                                                        atomicReference8 = atomicReference7;
                                                                                                                        z718 = z717;
                                                                                                                        c7294sK02 = c7294sK0;
                                                                                                                        set2 = set;
                                                                                                                        c4536hI07 = c4536hI06;
                                                                                                                        String str120 = str47;
                                                                                                                        context8 = context7;
                                                                                                                        str55 = str51;
                                                                                                                        str56 = str120;
                                                                                                                        a4 = LX2.a(th);
                                                                                                                        enumC7579tT11 = enumC7579tT8;
                                                                                                                        z9 = z6;
                                                                                                                        atomicReference10 = atomicReference8;
                                                                                                                        z7111 = z718;
                                                                                                                        context11 = context8;
                                                                                                                        c4536hI09 = c4536hI07;
                                                                                                                        ug115 = ug112;
                                                                                                                        v4115 = v4113;
                                                                                                                        c7294sK03 = c7294sK02;
                                                                                                                        str66 = str53;
                                                                                                                        Set set14 = set2;
                                                                                                                        str67 = str42;
                                                                                                                        c0157Bm27 = c0157Bm26;
                                                                                                                        str68 = str50;
                                                                                                                        str69 = str49;
                                                                                                                        str70 = str52;
                                                                                                                        str71 = str56;
                                                                                                                        str72 = str54;
                                                                                                                        str73 = str55;
                                                                                                                        set5 = set14;
                                                                                                                        if (SK1.b(a4)) {
                                                                                                                        }
                                                                                                                        interfaceC0439Ef0 = (InterfaceC0439Ef0) a4;
                                                                                                                        ug116 = new UG1();
                                                                                                                        ug116.N = "";
                                                                                                                        str74 = str73;
                                                                                                                        tg1 = new TG1();
                                                                                                                        try {
                                                                                                                            LV a14 = AbstractC7349sY.a();
                                                                                                                            C8973z21 c8973z21 = new C8973z21(v4115, context11, c4536hI09, ug116, tg1, null);
                                                                                                                            tg12 = tg1;
                                                                                                                            v4116 = v4115;
                                                                                                                            try {
                                                                                                                                i21.o0 = v4116;
                                                                                                                                i21.R = ug115;
                                                                                                                                try {
                                                                                                                                    i21.S = str67;
                                                                                                                                    i21.T = str66;
                                                                                                                                    ug117 = ug115;
                                                                                                                                    context12 = context11;
                                                                                                                                    try {
                                                                                                                                        i21.U = context12;
                                                                                                                                        i21.V = z7111;
                                                                                                                                        i21.W = atomicReference10;
                                                                                                                                        i21.X = c4536hI09;
                                                                                                                                        i21.Y = c0157Bm27;
                                                                                                                                        i21.Z = str68;
                                                                                                                                        try {
                                                                                                                                            i21.a0 = str69;
                                                                                                                                            i21.b0 = str70;
                                                                                                                                            i21.c0 = str71;
                                                                                                                                            i21.d0 = str72;
                                                                                                                                            z7112 = z7111;
                                                                                                                                            try {
                                                                                                                                                i21.e0 = str74;
                                                                                                                                                str74 = str74;
                                                                                                                                                set8 = set6;
                                                                                                                                                try {
                                                                                                                                                    i21.f0 = set8;
                                                                                                                                                    set6 = set8;
                                                                                                                                                    try {
                                                                                                                                                        i21.g0 = interfaceC0439Ef0;
                                                                                                                                                        i21.h0 = ug116;
                                                                                                                                                        interfaceC0439Ef0 = interfaceC0439Ef0;
                                                                                                                                                        try {
                                                                                                                                                            i21.i0 = tg12;
                                                                                                                                                            tg12 = tg12;
                                                                                                                                                            try {
                                                                                                                                                                i21.j0 = null;
                                                                                                                                                                i21.k0 = null;
                                                                                                                                                                z10 = z9;
                                                                                                                                                                try {
                                                                                                                                                                    i21.m0 = z10;
                                                                                                                                                                    z9 = z10;
                                                                                                                                                                } catch (Throwable th7) {
                                                                                                                                                                    th = th7;
                                                                                                                                                                    z9 = z10;
                                                                                                                                                                }
                                                                                                                                                            } catch (Throwable th8) {
                                                                                                                                                                th = th8;
                                                                                                                                                            }
                                                                                                                                                        } catch (Throwable th9) {
                                                                                                                                                            th = th9;
                                                                                                                                                            tg12 = tg12;
                                                                                                                                                        }
                                                                                                                                                    } catch (Throwable th10) {
                                                                                                                                                        th = th10;
                                                                                                                                                        interfaceC0439Ef0 = interfaceC0439Ef0;
                                                                                                                                                    }
                                                                                                                                                } catch (Throwable th11) {
                                                                                                                                                    th = th11;
                                                                                                                                                    set6 = set8;
                                                                                                                                                }
                                                                                                                                            } catch (Throwable th12) {
                                                                                                                                                th = th12;
                                                                                                                                                str74 = str74;
                                                                                                                                            }
                                                                                                                                        } catch (Throwable th13) {
                                                                                                                                            th = th13;
                                                                                                                                            z7112 = z7111;
                                                                                                                                        }
                                                                                                                                    } catch (Throwable th14) {
                                                                                                                                        th = th14;
                                                                                                                                        z7112 = z7111;
                                                                                                                                    }
                                                                                                                                } catch (Throwable th15) {
                                                                                                                                    th = th15;
                                                                                                                                    z7112 = z7111;
                                                                                                                                    ug117 = ug115;
                                                                                                                                    enumC7579tT12 = enumC7579tT11;
                                                                                                                                    context12 = context11;
                                                                                                                                    ug118 = ug117;
                                                                                                                                    c4536hI010 = c4536hI09;
                                                                                                                                    ug119 = ug116;
                                                                                                                                    set7 = set6;
                                                                                                                                    atomicReference11 = atomicReference10;
                                                                                                                                    interfaceC0439Ef02 = interfaceC0439Ef0;
                                                                                                                                    z7113 = z7112;
                                                                                                                                    String str121 = str74;
                                                                                                                                    context13 = context12;
                                                                                                                                    c0157Bm28 = c0157Bm27;
                                                                                                                                    tg13 = tg12;
                                                                                                                                    v4117 = v4116;
                                                                                                                                    str75 = str121;
                                                                                                                                    a5 = LX2.a(th);
                                                                                                                                    enumC7579tT13 = enumC7579tT12;
                                                                                                                                    String str122 = str69;
                                                                                                                                    String str123 = str71;
                                                                                                                                    atomicReference12 = atomicReference11;
                                                                                                                                    set9 = set7;
                                                                                                                                    c0157Bm29 = c0157Bm28;
                                                                                                                                    ug120 = ug118;
                                                                                                                                    serializable = a5;
                                                                                                                                    v4118 = v4117;
                                                                                                                                    interfaceC0439Ef03 = interfaceC0439Ef02;
                                                                                                                                    tg14 = tg13;
                                                                                                                                    context14 = context13;
                                                                                                                                    str76 = str72;
                                                                                                                                    c4536hI011 = c4536hI010;
                                                                                                                                    str77 = str75;
                                                                                                                                    UG1 ug126 = ug119;
                                                                                                                                    str78 = str68;
                                                                                                                                    String str124 = str70;
                                                                                                                                    z7114 = z7113;
                                                                                                                                    a6 = SK1.a(serializable);
                                                                                                                                    if (SK1.b(serializable)) {
                                                                                                                                    }
                                                                                                                                    enumC4457gz0 = (EnumC4457gz0) serializable;
                                                                                                                                    if (enumC4457gz0 == null) {
                                                                                                                                    }
                                                                                                                                    enumC4457gz02 = enumC4457gz0;
                                                                                                                                    if (a6 == null) {
                                                                                                                                    }
                                                                                                                                    if (tg14.N <= 0) {
                                                                                                                                    }
                                                                                                                                    enumC7579tT14 = enumC7579tT13;
                                                                                                                                    context15 = context14;
                                                                                                                                    str82 = str81;
                                                                                                                                    str83 = str77;
                                                                                                                                    v4119 = v4118;
                                                                                                                                    str84 = str80;
                                                                                                                                    c0157Bm210 = c0157Bm29;
                                                                                                                                    atomicReference13 = atomicReference12;
                                                                                                                                    set10 = set9;
                                                                                                                                    str85 = str76;
                                                                                                                                    interfaceC0439Ef04 = interfaceC0439Ef03;
                                                                                                                                    enumC4457gz03 = enumC4457gz02;
                                                                                                                                    z11 = z9;
                                                                                                                                    ug121 = ug120;
                                                                                                                                    z7115 = z7114;
                                                                                                                                    str86 = str79;
                                                                                                                                    AtomicInteger atomicInteger = AbstractC8766yD0.a;
                                                                                                                                    String str125 = str83;
                                                                                                                                    String str126 = str85;
                                                                                                                                    String str127 = str86;
                                                                                                                                    String str128 = str84;
                                                                                                                                    AbstractC8766yD0.c("t0.5", "pre-socket-done reconnect=" + i21.q0);
                                                                                                                                    if (!i21.p0.i2) {
                                                                                                                                    }
                                                                                                                                    return C0589Fq2.a;
                                                                                                                                }
                                                                                                                            } catch (Throwable th16) {
                                                                                                                                th = th16;
                                                                                                                                z7112 = z7111;
                                                                                                                                ug117 = ug115;
                                                                                                                                enumC7579tT12 = enumC7579tT11;
                                                                                                                            }
                                                                                                                        } catch (Throwable th17) {
                                                                                                                            th = th17;
                                                                                                                            z7112 = z7111;
                                                                                                                            tg12 = tg1;
                                                                                                                            v4116 = v4115;
                                                                                                                            enumC7579tT12 = enumC7579tT11;
                                                                                                                            ug117 = ug115;
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            i21.n0 = 19;
                                                                                                                            h7 = KX2.h(a14, c8973z21, i21);
                                                                                                                            enumC7579tT12 = enumC7579tT11;
                                                                                                                            if (h7 != enumC7579tT12) {
                                                                                                                            }
                                                                                                                        } catch (Throwable th18) {
                                                                                                                            th = th18;
                                                                                                                            enumC7579tT12 = enumC7579tT11;
                                                                                                                            ug118 = ug117;
                                                                                                                            c4536hI010 = c4536hI09;
                                                                                                                            ug119 = ug116;
                                                                                                                            set7 = set6;
                                                                                                                            atomicReference11 = atomicReference10;
                                                                                                                            interfaceC0439Ef02 = interfaceC0439Ef0;
                                                                                                                            z7113 = z7112;
                                                                                                                            String str1212 = str74;
                                                                                                                            context13 = context12;
                                                                                                                            c0157Bm28 = c0157Bm27;
                                                                                                                            tg13 = tg12;
                                                                                                                            v4117 = v4116;
                                                                                                                            str75 = str1212;
                                                                                                                            a5 = LX2.a(th);
                                                                                                                            enumC7579tT13 = enumC7579tT12;
                                                                                                                            String str1222 = str69;
                                                                                                                            String str1232 = str71;
                                                                                                                            atomicReference12 = atomicReference11;
                                                                                                                            set9 = set7;
                                                                                                                            c0157Bm29 = c0157Bm28;
                                                                                                                            ug120 = ug118;
                                                                                                                            serializable = a5;
                                                                                                                            v4118 = v4117;
                                                                                                                            interfaceC0439Ef03 = interfaceC0439Ef02;
                                                                                                                            tg14 = tg13;
                                                                                                                            context14 = context13;
                                                                                                                            str76 = str72;
                                                                                                                            c4536hI011 = c4536hI010;
                                                                                                                            str77 = str75;
                                                                                                                            UG1 ug1262 = ug119;
                                                                                                                            str78 = str68;
                                                                                                                            String str1242 = str70;
                                                                                                                            z7114 = z7113;
                                                                                                                            a6 = SK1.a(serializable);
                                                                                                                            if (SK1.b(serializable)) {
                                                                                                                            }
                                                                                                                            enumC4457gz0 = (EnumC4457gz0) serializable;
                                                                                                                            if (enumC4457gz0 == null) {
                                                                                                                            }
                                                                                                                            enumC4457gz02 = enumC4457gz0;
                                                                                                                            if (a6 == null) {
                                                                                                                            }
                                                                                                                            if (tg14.N <= 0) {
                                                                                                                            }
                                                                                                                            enumC7579tT14 = enumC7579tT13;
                                                                                                                            context15 = context14;
                                                                                                                            str82 = str81;
                                                                                                                            str83 = str77;
                                                                                                                            v4119 = v4118;
                                                                                                                            str84 = str80;
                                                                                                                            c0157Bm210 = c0157Bm29;
                                                                                                                            atomicReference13 = atomicReference12;
                                                                                                                            set10 = set9;
                                                                                                                            str85 = str76;
                                                                                                                            interfaceC0439Ef04 = interfaceC0439Ef03;
                                                                                                                            enumC4457gz03 = enumC4457gz02;
                                                                                                                            z11 = z9;
                                                                                                                            ug121 = ug120;
                                                                                                                            z7115 = z7114;
                                                                                                                            str86 = str79;
                                                                                                                            AtomicInteger atomicInteger2 = AbstractC8766yD0.a;
                                                                                                                            String str1252 = str83;
                                                                                                                            String str1262 = str85;
                                                                                                                            String str1272 = str86;
                                                                                                                            String str1282 = str84;
                                                                                                                            AbstractC8766yD0.c("t0.5", "pre-socket-done reconnect=" + i21.q0);
                                                                                                                            if (!i21.p0.i2) {
                                                                                                                            }
                                                                                                                            return C0589Fq2.a;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } catch (Throwable th19) {
                                                                                                                    th = th19;
                                                                                                                    z5 = z7;
                                                                                                                }
                                                                                                            } catch (Throwable th20) {
                                                                                                                th = th20;
                                                                                                                c7294sK0 = c7294sK0;
                                                                                                            }
                                                                                                        } catch (Throwable th21) {
                                                                                                            th = th21;
                                                                                                            set = set;
                                                                                                        }
                                                                                                    } catch (Throwable th22) {
                                                                                                        th = th22;
                                                                                                        str46 = str46;
                                                                                                    }
                                                                                                } catch (Throwable th23) {
                                                                                                    th = th23;
                                                                                                    str46 = str46;
                                                                                                }
                                                                                            } catch (Throwable th24) {
                                                                                                th = th24;
                                                                                                str47 = str47;
                                                                                            }
                                                                                        } catch (Throwable th25) {
                                                                                            th = th25;
                                                                                            str53 = str45;
                                                                                            enumC7579tT8 = enumC7579tT7;
                                                                                            ug112 = ug111;
                                                                                            v4113 = v4112;
                                                                                            z6 = z5;
                                                                                            str54 = str46;
                                                                                            atomicReference8 = atomicReference7;
                                                                                            z718 = z717;
                                                                                            c7294sK02 = c7294sK0;
                                                                                            set2 = set;
                                                                                            c4536hI07 = c4536hI06;
                                                                                            String str1202 = str47;
                                                                                            context8 = context7;
                                                                                            str55 = str51;
                                                                                            str56 = str1202;
                                                                                            a4 = LX2.a(th);
                                                                                            enumC7579tT11 = enumC7579tT8;
                                                                                            z9 = z6;
                                                                                            atomicReference10 = atomicReference8;
                                                                                            z7111 = z718;
                                                                                            context11 = context8;
                                                                                            c4536hI09 = c4536hI07;
                                                                                            ug115 = ug112;
                                                                                            v4115 = v4113;
                                                                                            c7294sK03 = c7294sK02;
                                                                                            str66 = str53;
                                                                                            Set set142 = set2;
                                                                                            str67 = str42;
                                                                                            c0157Bm27 = c0157Bm26;
                                                                                            str68 = str50;
                                                                                            str69 = str49;
                                                                                            str70 = str52;
                                                                                            str71 = str56;
                                                                                            str72 = str54;
                                                                                            str73 = str55;
                                                                                            set5 = set142;
                                                                                            if (SK1.b(a4)) {
                                                                                            }
                                                                                            interfaceC0439Ef0 = (InterfaceC0439Ef0) a4;
                                                                                            ug116 = new UG1();
                                                                                            ug116.N = "";
                                                                                            str74 = str73;
                                                                                            tg1 = new TG1();
                                                                                            LV a142 = AbstractC7349sY.a();
                                                                                            C8973z21 c8973z212 = new C8973z21(v4115, context11, c4536hI09, ug116, tg1, null);
                                                                                            tg12 = tg1;
                                                                                            v4116 = v4115;
                                                                                            i21.o0 = v4116;
                                                                                            i21.R = ug115;
                                                                                            i21.S = str67;
                                                                                            i21.T = str66;
                                                                                            ug117 = ug115;
                                                                                            context12 = context11;
                                                                                            i21.U = context12;
                                                                                            i21.V = z7111;
                                                                                            i21.W = atomicReference10;
                                                                                            i21.X = c4536hI09;
                                                                                            i21.Y = c0157Bm27;
                                                                                            i21.Z = str68;
                                                                                            i21.a0 = str69;
                                                                                            i21.b0 = str70;
                                                                                            i21.c0 = str71;
                                                                                            i21.d0 = str72;
                                                                                            z7112 = z7111;
                                                                                            i21.e0 = str74;
                                                                                            str74 = str74;
                                                                                            set8 = set6;
                                                                                            i21.f0 = set8;
                                                                                            set6 = set8;
                                                                                            i21.g0 = interfaceC0439Ef0;
                                                                                            i21.h0 = ug116;
                                                                                            interfaceC0439Ef0 = interfaceC0439Ef0;
                                                                                            i21.i0 = tg12;
                                                                                            tg12 = tg12;
                                                                                            i21.j0 = null;
                                                                                            i21.k0 = null;
                                                                                            z10 = z9;
                                                                                            i21.m0 = z10;
                                                                                            z9 = z10;
                                                                                            i21.n0 = 19;
                                                                                            h7 = KX2.h(a142, c8973z212, i21);
                                                                                            enumC7579tT12 = enumC7579tT11;
                                                                                            if (h7 != enumC7579tT12) {
                                                                                            }
                                                                                        }
                                                                                    } catch (Throwable th26) {
                                                                                        th = th26;
                                                                                        str52 = str48;
                                                                                        str53 = str45;
                                                                                    }
                                                                                } catch (Throwable th27) {
                                                                                    th = th27;
                                                                                    str52 = str48;
                                                                                }
                                                                            }
                                                                        } catch (Throwable th28) {
                                                                            th = th28;
                                                                            z2 = z4;
                                                                        }
                                                                    } catch (Throwable th29) {
                                                                        th = th29;
                                                                        str40 = str40;
                                                                    }
                                                                } catch (Throwable th30) {
                                                                    th = th30;
                                                                    str39 = str39;
                                                                }
                                                            } catch (Throwable th31) {
                                                                th = th31;
                                                                str38 = str38;
                                                                ug19 = ug18;
                                                            }
                                                        } catch (Throwable th32) {
                                                            th = th32;
                                                            str38 = str38;
                                                            ug19 = ug18;
                                                            enumC7579tT6 = enumC7579tT5;
                                                            interfaceC7329sT11 = interfaceC7329sT10;
                                                            str41 = str39;
                                                            v4111 = v4110;
                                                            str42 = str19;
                                                            str43 = str35;
                                                            str44 = str40;
                                                            a3 = LX2.a(th);
                                                            enumC7579tT7 = enumC7579tT6;
                                                            str45 = str43;
                                                            z5 = z2;
                                                            ug111 = ug19;
                                                            str46 = str44;
                                                            c0157Bm26 = c0157Bm25;
                                                            c4536hI06 = c4536hI05;
                                                            v4112 = v4111;
                                                            str47 = str41;
                                                            interfaceC7329sT12 = interfaceC7329sT11;
                                                            atomicReference7 = atomicReference6;
                                                            str48 = str38;
                                                            z717 = z716;
                                                            str49 = str37;
                                                            context7 = context6;
                                                            str50 = str36;
                                                            C1727Qp1 i42 = AbstractC4068fQ2.i("", M30.N);
                                                            if (SK1.b(a3)) {
                                                            }
                                                            C1727Qp1 c1727Qp132 = (C1727Qp1) a3;
                                                            str51 = (String) c1727Qp132.a();
                                                            set = (Set) c1727Qp132.b();
                                                            c7294sK0 = C7294sK0.j0;
                                                            IW1 d32 = IW1.g.d(i21.p0.getApplicationContext());
                                                            i21.o0 = interfaceC7329sT12;
                                                            i21.R = v4112;
                                                            i21.S = ug111;
                                                            i21.T = str42;
                                                            i21.U = str45;
                                                            i21.V = context7;
                                                            i21.W = z717;
                                                            i21.X = atomicReference7;
                                                            i21.Y = c4536hI06;
                                                            i21.Z = c0157Bm26;
                                                            i21.a0 = str50;
                                                            i21.b0 = str49;
                                                            str52 = str48;
                                                            i21.c0 = str52;
                                                            str53 = str45;
                                                            i21.d0 = str47;
                                                            str47 = str47;
                                                            i21.e0 = str46;
                                                            i21.f0 = str51;
                                                            str46 = str46;
                                                            i21.g0 = set;
                                                            set = set;
                                                            i21.h0 = c7294sK0;
                                                            i21.i0 = interfaceC7329sT12;
                                                            c7294sK0 = c7294sK0;
                                                            z7 = z5;
                                                            i21.m0 = z7;
                                                            z5 = z7;
                                                            i21.n0 = 17;
                                                            B = d32.B(i21);
                                                            enumC7579tT9 = enumC7579tT7;
                                                            if (B != enumC7579tT9) {
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th33) {
                                                    th = th33;
                                                    z2 = z3;
                                                    enumC7579tT4 = enumC7579tT3;
                                                    String str1152 = str24;
                                                    v419 = v418;
                                                    str31 = str1152;
                                                    String str1162 = str28;
                                                    str32 = str30;
                                                    str33 = str1162;
                                                    a2 = LX2.a(th);
                                                    ug18 = ug17;
                                                    enumC7579tT5 = enumC7579tT4;
                                                    v4110 = v419;
                                                    interfaceC7329sT10 = interfaceC7329sT9;
                                                    String str1172 = str33;
                                                    String str1182 = str31;
                                                    str35 = str20;
                                                    context6 = context5;
                                                    z716 = z715;
                                                    atomicReference6 = atomicReference5;
                                                    c4536hI05 = c4536hI04;
                                                    c0157Bm25 = c0157Bm24;
                                                    str36 = str32;
                                                    str37 = str29;
                                                    str38 = str1172;
                                                    if (SK1.b(a2)) {
                                                    }
                                                    str39 = str1182;
                                                    String str1192 = (String) a2;
                                                    MayaForegroundService mayaForegroundService292 = i21.p0;
                                                    str40 = str1192;
                                                    LV a132 = AbstractC7349sY.a();
                                                    C5724m21 c5724m212 = new C5724m21(mayaForegroundService292, c4536hI05, v4110, null);
                                                    i21.o0 = interfaceC7329sT10;
                                                    i21.R = v4110;
                                                    i21.S = ug18;
                                                    i21.T = str19;
                                                    i21.U = str35;
                                                    i21.V = context6;
                                                    i21.W = z716;
                                                    i21.X = atomicReference6;
                                                    i21.Y = c4536hI05;
                                                    i21.Z = c0157Bm25;
                                                    i21.a0 = str36;
                                                    i21.b0 = str37;
                                                    str38 = str38;
                                                    i21.c0 = str38;
                                                    ug19 = ug18;
                                                    i21.d0 = str39;
                                                    str39 = str39;
                                                    i21.e0 = str40;
                                                    str40 = str40;
                                                    z4 = z2;
                                                    i21.m0 = z4;
                                                    z2 = z4;
                                                    i21.n0 = 16;
                                                    h5 = KX2.h(a132, c5724m212, i21);
                                                    enumC7579tT6 = enumC7579tT5;
                                                    if (h5 != enumC7579tT6) {
                                                    }
                                                }
                                            } catch (Throwable th34) {
                                                th = th34;
                                                str24 = str24;
                                            }
                                        } catch (Throwable th35) {
                                            th = th35;
                                            interfaceC7329sT9 = interfaceC7329sT8;
                                        }
                                    } catch (Throwable th36) {
                                        th = th36;
                                        str28 = str25;
                                        enumC7579tT4 = enumC7579tT3;
                                        interfaceC7329sT9 = interfaceC7329sT8;
                                        String str11522 = str24;
                                        v419 = v418;
                                        str31 = str11522;
                                        String str11622 = str28;
                                        str32 = str30;
                                        str33 = str11622;
                                        a2 = LX2.a(th);
                                        ug18 = ug17;
                                        enumC7579tT5 = enumC7579tT4;
                                        v4110 = v419;
                                        interfaceC7329sT10 = interfaceC7329sT9;
                                        String str11722 = str33;
                                        String str11822 = str31;
                                        str35 = str20;
                                        context6 = context5;
                                        z716 = z715;
                                        atomicReference6 = atomicReference5;
                                        c4536hI05 = c4536hI04;
                                        c0157Bm25 = c0157Bm24;
                                        str36 = str32;
                                        str37 = str29;
                                        str38 = str11722;
                                        if (SK1.b(a2)) {
                                        }
                                        str39 = str11822;
                                        String str11922 = (String) a2;
                                        MayaForegroundService mayaForegroundService2922 = i21.p0;
                                        str40 = str11922;
                                        LV a1322 = AbstractC7349sY.a();
                                        C5724m21 c5724m2122 = new C5724m21(mayaForegroundService2922, c4536hI05, v4110, null);
                                        i21.o0 = interfaceC7329sT10;
                                        i21.R = v4110;
                                        i21.S = ug18;
                                        i21.T = str19;
                                        i21.U = str35;
                                        i21.V = context6;
                                        i21.W = z716;
                                        i21.X = atomicReference6;
                                        i21.Y = c4536hI05;
                                        i21.Z = c0157Bm25;
                                        i21.a0 = str36;
                                        i21.b0 = str37;
                                        str38 = str38;
                                        i21.c0 = str38;
                                        ug19 = ug18;
                                        i21.d0 = str39;
                                        str39 = str39;
                                        i21.e0 = str40;
                                        str40 = str40;
                                        z4 = z2;
                                        i21.m0 = z4;
                                        z2 = z4;
                                        i21.n0 = 16;
                                        h5 = KX2.h(a1322, c5724m2122, i21);
                                        enumC7579tT6 = enumC7579tT5;
                                        if (h5 != enumC7579tT6) {
                                        }
                                    }
                                } catch (Throwable th37) {
                                    th = th37;
                                    str28 = str25;
                                    str29 = str26;
                                    enumC7579tT4 = enumC7579tT3;
                                    interfaceC7329sT9 = interfaceC7329sT8;
                                    String str115222 = str24;
                                    v419 = v418;
                                    str31 = str115222;
                                    String str116222 = str28;
                                    str32 = str30;
                                    str33 = str116222;
                                    a2 = LX2.a(th);
                                    ug18 = ug17;
                                    enumC7579tT5 = enumC7579tT4;
                                    v4110 = v419;
                                    interfaceC7329sT10 = interfaceC7329sT9;
                                    String str117222 = str33;
                                    String str118222 = str31;
                                    str35 = str20;
                                    context6 = context5;
                                    z716 = z715;
                                    atomicReference6 = atomicReference5;
                                    c4536hI05 = c4536hI04;
                                    c0157Bm25 = c0157Bm24;
                                    str36 = str32;
                                    str37 = str29;
                                    str38 = str117222;
                                    if (SK1.b(a2)) {
                                    }
                                    str39 = str118222;
                                    String str119222 = (String) a2;
                                    MayaForegroundService mayaForegroundService29222 = i21.p0;
                                    str40 = str119222;
                                    LV a13222 = AbstractC7349sY.a();
                                    C5724m21 c5724m21222 = new C5724m21(mayaForegroundService29222, c4536hI05, v4110, null);
                                    i21.o0 = interfaceC7329sT10;
                                    i21.R = v4110;
                                    i21.S = ug18;
                                    i21.T = str19;
                                    i21.U = str35;
                                    i21.V = context6;
                                    i21.W = z716;
                                    i21.X = atomicReference6;
                                    i21.Y = c4536hI05;
                                    i21.Z = c0157Bm25;
                                    i21.a0 = str36;
                                    i21.b0 = str37;
                                    str38 = str38;
                                    i21.c0 = str38;
                                    ug19 = ug18;
                                    i21.d0 = str39;
                                    str39 = str39;
                                    i21.e0 = str40;
                                    str40 = str40;
                                    z4 = z2;
                                    i21.m0 = z4;
                                    z2 = z4;
                                    i21.n0 = 16;
                                    h5 = KX2.h(a13222, c5724m21222, i21);
                                    enumC7579tT6 = enumC7579tT5;
                                    if (h5 != enumC7579tT6) {
                                    }
                                }
                            } catch (Throwable th38) {
                                th = th38;
                                str28 = str25;
                                str29 = str26;
                                str30 = str27;
                            }
                            if (h4 == enumC7579tT4) {
                                return enumC7579tT4;
                            }
                            v419 = v418;
                            str31 = str24;
                            str32 = str30;
                            str33 = str28;
                            try {
                                a2 = (String) h4;
                            } catch (Throwable th39) {
                                th = th39;
                                a2 = LX2.a(th);
                                ug18 = ug17;
                                enumC7579tT5 = enumC7579tT4;
                                v4110 = v419;
                                interfaceC7329sT10 = interfaceC7329sT9;
                                String str1172222 = str33;
                                String str1182222 = str31;
                                str35 = str20;
                                context6 = context5;
                                z716 = z715;
                                atomicReference6 = atomicReference5;
                                c4536hI05 = c4536hI04;
                                c0157Bm25 = c0157Bm24;
                                str36 = str32;
                                str37 = str29;
                                str38 = str1172222;
                                if (SK1.b(a2)) {
                                }
                                str39 = str1182222;
                                String str1192222 = (String) a2;
                                MayaForegroundService mayaForegroundService292222 = i21.p0;
                                str40 = str1192222;
                                LV a132222 = AbstractC7349sY.a();
                                C5724m21 c5724m212222 = new C5724m21(mayaForegroundService292222, c4536hI05, v4110, null);
                                i21.o0 = interfaceC7329sT10;
                                i21.R = v4110;
                                i21.S = ug18;
                                i21.T = str19;
                                i21.U = str35;
                                i21.V = context6;
                                i21.W = z716;
                                i21.X = atomicReference6;
                                i21.Y = c4536hI05;
                                i21.Z = c0157Bm25;
                                i21.a0 = str36;
                                i21.b0 = str37;
                                str38 = str38;
                                i21.c0 = str38;
                                ug19 = ug18;
                                i21.d0 = str39;
                                str39 = str39;
                                i21.e0 = str40;
                                str40 = str40;
                                z4 = z2;
                                i21.m0 = z4;
                                z2 = z4;
                                i21.n0 = 16;
                                h5 = KX2.h(a132222, c5724m212222, i21);
                                enumC7579tT6 = enumC7579tT5;
                                if (h5 != enumC7579tT6) {
                                }
                            }
                            ug18 = ug17;
                            enumC7579tT5 = enumC7579tT4;
                            v4110 = v419;
                            interfaceC7329sT10 = interfaceC7329sT9;
                            String str11722222 = str33;
                            String str11822222 = str31;
                            str35 = str20;
                            context6 = context5;
                            z716 = z715;
                            atomicReference6 = atomicReference5;
                            c4536hI05 = c4536hI04;
                            c0157Bm25 = c0157Bm24;
                            str36 = str32;
                            str37 = str29;
                            str38 = str11722222;
                            if (SK1.b(a2)) {
                                a2 = "";
                            }
                            str39 = str11822222;
                            String str11922222 = (String) a2;
                            MayaForegroundService mayaForegroundService2922222 = i21.p0;
                            str40 = str11922222;
                            LV a1322222 = AbstractC7349sY.a();
                            C5724m21 c5724m2122222 = new C5724m21(mayaForegroundService2922222, c4536hI05, v4110, null);
                            i21.o0 = interfaceC7329sT10;
                            i21.R = v4110;
                            i21.S = ug18;
                            i21.T = str19;
                            i21.U = str35;
                            i21.V = context6;
                            i21.W = z716;
                            i21.X = atomicReference6;
                            i21.Y = c4536hI05;
                            i21.Z = c0157Bm25;
                            i21.a0 = str36;
                            i21.b0 = str37;
                            str38 = str38;
                            i21.c0 = str38;
                            ug19 = ug18;
                            i21.d0 = str39;
                            str39 = str39;
                            i21.e0 = str40;
                            str40 = str40;
                            z4 = z2;
                            i21.m0 = z4;
                            z2 = z4;
                            i21.n0 = 16;
                            h5 = KX2.h(a1322222, c5724m2122222, i21);
                            enumC7579tT6 = enumC7579tT5;
                            if (h5 != enumC7579tT6) {
                                return enumC7579tT6;
                            }
                            interfaceC7329sT11 = interfaceC7329sT10;
                            z5 = z2;
                            str41 = str39;
                            ug110 = ug19;
                            v4111 = v4110;
                            str42 = str19;
                            str43 = str35;
                            str44 = str40;
                            try {
                                a3 = (C1727Qp1) h5;
                                enumC7579tT7 = enumC7579tT6;
                                str45 = str43;
                                ug111 = ug110;
                            } catch (Throwable th40) {
                                th = th40;
                                ug19 = ug110;
                                z2 = z5;
                                a3 = LX2.a(th);
                                enumC7579tT7 = enumC7579tT6;
                                str45 = str43;
                                z5 = z2;
                                ug111 = ug19;
                                str46 = str44;
                                c0157Bm26 = c0157Bm25;
                                c4536hI06 = c4536hI05;
                                v4112 = v4111;
                                str47 = str41;
                                interfaceC7329sT12 = interfaceC7329sT11;
                                atomicReference7 = atomicReference6;
                                str48 = str38;
                                z717 = z716;
                                str49 = str37;
                                context7 = context6;
                                str50 = str36;
                                C1727Qp1 i422 = AbstractC4068fQ2.i("", M30.N);
                                if (SK1.b(a3)) {
                                }
                                C1727Qp1 c1727Qp1322 = (C1727Qp1) a3;
                                str51 = (String) c1727Qp1322.a();
                                set = (Set) c1727Qp1322.b();
                                c7294sK0 = C7294sK0.j0;
                                IW1 d322 = IW1.g.d(i21.p0.getApplicationContext());
                                i21.o0 = interfaceC7329sT12;
                                i21.R = v4112;
                                i21.S = ug111;
                                i21.T = str42;
                                i21.U = str45;
                                i21.V = context7;
                                i21.W = z717;
                                i21.X = atomicReference7;
                                i21.Y = c4536hI06;
                                i21.Z = c0157Bm26;
                                i21.a0 = str50;
                                i21.b0 = str49;
                                str52 = str48;
                                i21.c0 = str52;
                                str53 = str45;
                                i21.d0 = str47;
                                str47 = str47;
                                i21.e0 = str46;
                                i21.f0 = str51;
                                str46 = str46;
                                i21.g0 = set;
                                set = set;
                                i21.h0 = c7294sK0;
                                i21.i0 = interfaceC7329sT12;
                                c7294sK0 = c7294sK0;
                                z7 = z5;
                                i21.m0 = z7;
                                z5 = z7;
                                i21.n0 = 17;
                                B = d322.B(i21);
                                enumC7579tT9 = enumC7579tT7;
                                if (B != enumC7579tT9) {
                                }
                            }
                            str46 = str44;
                            c0157Bm26 = c0157Bm25;
                            c4536hI06 = c4536hI05;
                            v4112 = v4111;
                            str47 = str41;
                            interfaceC7329sT12 = interfaceC7329sT11;
                            atomicReference7 = atomicReference6;
                            str48 = str38;
                            z717 = z716;
                            str49 = str37;
                            context7 = context6;
                            str50 = str36;
                            C1727Qp1 i4222 = AbstractC4068fQ2.i("", M30.N);
                            if (SK1.b(a3)) {
                                a3 = i4222;
                            }
                            C1727Qp1 c1727Qp13222 = (C1727Qp1) a3;
                            str51 = (String) c1727Qp13222.a();
                            set = (Set) c1727Qp13222.b();
                            c7294sK0 = C7294sK0.j0;
                            IW1 d3222 = IW1.g.d(i21.p0.getApplicationContext());
                            i21.o0 = interfaceC7329sT12;
                            i21.R = v4112;
                            i21.S = ug111;
                            i21.T = str42;
                            i21.U = str45;
                            i21.V = context7;
                            i21.W = z717;
                            i21.X = atomicReference7;
                            i21.Y = c4536hI06;
                            i21.Z = c0157Bm26;
                            i21.a0 = str50;
                            i21.b0 = str49;
                            str52 = str48;
                            i21.c0 = str52;
                            str53 = str45;
                            i21.d0 = str47;
                            str47 = str47;
                            i21.e0 = str46;
                            i21.f0 = str51;
                            str46 = str46;
                            i21.g0 = set;
                            set = set;
                            i21.h0 = c7294sK0;
                            i21.i0 = interfaceC7329sT12;
                            c7294sK0 = c7294sK0;
                            z7 = z5;
                            i21.m0 = z7;
                            z5 = z7;
                            i21.n0 = 17;
                            B = d3222.B(i21);
                            enumC7579tT9 = enumC7579tT7;
                            if (B != enumC7579tT9) {
                                return enumC7579tT9;
                            }
                            enumC7579tT10 = enumC7579tT9;
                            c4536hI08 = c4536hI06;
                            z719 = z717;
                            z6 = z5;
                            str57 = str53;
                            interfaceC7329sT13 = interfaceC7329sT12;
                            str58 = str51;
                            str56 = str47;
                            set3 = set;
                            ug113 = ug111;
                            atomicReference9 = atomicReference7;
                            context9 = context7;
                            str59 = str46;
                            c7294sK03 = c7294sK0;
                            try {
                                vu1 = (VU1) B;
                                Map map4 = AbstractC9182zs2.a;
                                try {
                                    b = AbstractC9182zs2.b(v4112.h);
                                    LV a15 = AbstractC7349sY.a();
                                    str61 = str56;
                                    try {
                                        E21 e21 = new E21(c4536hI08, null);
                                        i21.o0 = interfaceC7329sT12;
                                        i21.R = v4112;
                                        try {
                                            i21.S = ug113;
                                            i21.T = str42;
                                            i21.U = str57;
                                            i21.V = context9;
                                            i21.W = z719;
                                            i21.X = atomicReference9;
                                            i21.Y = c4536hI08;
                                            i21.Z = c0157Bm26;
                                            i21.a0 = str50;
                                            i21.b0 = str49;
                                            i21.c0 = str52;
                                            str56 = str61;
                                            i21.d0 = str56;
                                            str60 = str59;
                                            try {
                                                i21.e0 = str60;
                                                c4536hI07 = c4536hI08;
                                                str62 = str58;
                                                try {
                                                    i21.f0 = str62;
                                                    str58 = str62;
                                                    set4 = set3;
                                                    try {
                                                        i21.g0 = set4;
                                                        set3 = set4;
                                                        c7294sK04 = c7294sK03;
                                                        try {
                                                            i21.h0 = c7294sK04;
                                                            c7294sK03 = c7294sK04;
                                                            interfaceC7329sT14 = interfaceC7329sT13;
                                                            try {
                                                                i21.i0 = interfaceC7329sT14;
                                                                try {
                                                                    i21.j0 = b;
                                                                    i21.k0 = vu1;
                                                                    z8 = z6;
                                                                    try {
                                                                        i21.m0 = z8;
                                                                        z6 = z8;
                                                                        i21.n0 = 18;
                                                                        h6 = KX2.h(a15, e21, i21);
                                                                        enumC7579tT8 = enumC7579tT10;
                                                                    } catch (Throwable th41) {
                                                                        th = th41;
                                                                        z6 = z8;
                                                                        enumC7579tT8 = enumC7579tT10;
                                                                        atomicReference8 = atomicReference9;
                                                                        ug112 = ug113;
                                                                        v4113 = v4112;
                                                                        str55 = str58;
                                                                        str54 = str60;
                                                                        str53 = str57;
                                                                        set2 = set3;
                                                                        context8 = context9;
                                                                        c7294sK02 = c7294sK03;
                                                                        z718 = z719;
                                                                        a4 = LX2.a(th);
                                                                        enumC7579tT11 = enumC7579tT8;
                                                                        z9 = z6;
                                                                        atomicReference10 = atomicReference8;
                                                                        z7111 = z718;
                                                                        context11 = context8;
                                                                        c4536hI09 = c4536hI07;
                                                                        ug115 = ug112;
                                                                        v4115 = v4113;
                                                                        c7294sK03 = c7294sK02;
                                                                        str66 = str53;
                                                                        Set set1422 = set2;
                                                                        str67 = str42;
                                                                        c0157Bm27 = c0157Bm26;
                                                                        str68 = str50;
                                                                        str69 = str49;
                                                                        str70 = str52;
                                                                        str71 = str56;
                                                                        str72 = str54;
                                                                        str73 = str55;
                                                                        set5 = set1422;
                                                                        if (SK1.b(a4)) {
                                                                        }
                                                                        interfaceC0439Ef0 = (InterfaceC0439Ef0) a4;
                                                                        ug116 = new UG1();
                                                                        ug116.N = "";
                                                                        str74 = str73;
                                                                        tg1 = new TG1();
                                                                        LV a1422 = AbstractC7349sY.a();
                                                                        C8973z21 c8973z2122 = new C8973z21(v4115, context11, c4536hI09, ug116, tg1, null);
                                                                        tg12 = tg1;
                                                                        v4116 = v4115;
                                                                        i21.o0 = v4116;
                                                                        i21.R = ug115;
                                                                        i21.S = str67;
                                                                        i21.T = str66;
                                                                        ug117 = ug115;
                                                                        context12 = context11;
                                                                        i21.U = context12;
                                                                        i21.V = z7111;
                                                                        i21.W = atomicReference10;
                                                                        i21.X = c4536hI09;
                                                                        i21.Y = c0157Bm27;
                                                                        i21.Z = str68;
                                                                        i21.a0 = str69;
                                                                        i21.b0 = str70;
                                                                        i21.c0 = str71;
                                                                        i21.d0 = str72;
                                                                        z7112 = z7111;
                                                                        i21.e0 = str74;
                                                                        str74 = str74;
                                                                        set8 = set6;
                                                                        i21.f0 = set8;
                                                                        set6 = set8;
                                                                        i21.g0 = interfaceC0439Ef0;
                                                                        i21.h0 = ug116;
                                                                        interfaceC0439Ef0 = interfaceC0439Ef0;
                                                                        i21.i0 = tg12;
                                                                        tg12 = tg12;
                                                                        i21.j0 = null;
                                                                        i21.k0 = null;
                                                                        z10 = z9;
                                                                        i21.m0 = z10;
                                                                        z9 = z10;
                                                                        i21.n0 = 19;
                                                                        h7 = KX2.h(a1422, c8973z2122, i21);
                                                                        enumC7579tT12 = enumC7579tT11;
                                                                        if (h7 != enumC7579tT12) {
                                                                        }
                                                                    }
                                                                } catch (Throwable th42) {
                                                                    th = th42;
                                                                }
                                                            } catch (Throwable th43) {
                                                                th = th43;
                                                            }
                                                        } catch (Throwable th44) {
                                                            th = th44;
                                                            c7294sK03 = c7294sK04;
                                                        }
                                                    } catch (Throwable th45) {
                                                        th = th45;
                                                        set3 = set4;
                                                    }
                                                } catch (Throwable th46) {
                                                    th = th46;
                                                    str58 = str62;
                                                }
                                            } catch (Throwable th47) {
                                                th = th47;
                                                c4536hI07 = c4536hI08;
                                                enumC7579tT8 = enumC7579tT10;
                                                atomicReference8 = atomicReference9;
                                                ug112 = ug113;
                                                v4113 = v4112;
                                                str55 = str58;
                                                str54 = str60;
                                                str53 = str57;
                                                set2 = set3;
                                                context8 = context9;
                                                c7294sK02 = c7294sK03;
                                                z718 = z719;
                                                a4 = LX2.a(th);
                                                enumC7579tT11 = enumC7579tT8;
                                                z9 = z6;
                                                atomicReference10 = atomicReference8;
                                                z7111 = z718;
                                                context11 = context8;
                                                c4536hI09 = c4536hI07;
                                                ug115 = ug112;
                                                v4115 = v4113;
                                                c7294sK03 = c7294sK02;
                                                str66 = str53;
                                                Set set14222 = set2;
                                                str67 = str42;
                                                c0157Bm27 = c0157Bm26;
                                                str68 = str50;
                                                str69 = str49;
                                                str70 = str52;
                                                str71 = str56;
                                                str72 = str54;
                                                str73 = str55;
                                                set5 = set14222;
                                                if (SK1.b(a4)) {
                                                }
                                                interfaceC0439Ef0 = (InterfaceC0439Ef0) a4;
                                                ug116 = new UG1();
                                                ug116.N = "";
                                                str74 = str73;
                                                tg1 = new TG1();
                                                LV a14222 = AbstractC7349sY.a();
                                                C8973z21 c8973z21222 = new C8973z21(v4115, context11, c4536hI09, ug116, tg1, null);
                                                tg12 = tg1;
                                                v4116 = v4115;
                                                i21.o0 = v4116;
                                                i21.R = ug115;
                                                i21.S = str67;
                                                i21.T = str66;
                                                ug117 = ug115;
                                                context12 = context11;
                                                i21.U = context12;
                                                i21.V = z7111;
                                                i21.W = atomicReference10;
                                                i21.X = c4536hI09;
                                                i21.Y = c0157Bm27;
                                                i21.Z = str68;
                                                i21.a0 = str69;
                                                i21.b0 = str70;
                                                i21.c0 = str71;
                                                i21.d0 = str72;
                                                z7112 = z7111;
                                                i21.e0 = str74;
                                                str74 = str74;
                                                set8 = set6;
                                                i21.f0 = set8;
                                                set6 = set8;
                                                i21.g0 = interfaceC0439Ef0;
                                                i21.h0 = ug116;
                                                interfaceC0439Ef0 = interfaceC0439Ef0;
                                                i21.i0 = tg12;
                                                tg12 = tg12;
                                                i21.j0 = null;
                                                i21.k0 = null;
                                                z10 = z9;
                                                i21.m0 = z10;
                                                z9 = z10;
                                                i21.n0 = 19;
                                                h7 = KX2.h(a14222, c8973z21222, i21);
                                                enumC7579tT12 = enumC7579tT11;
                                                if (h7 != enumC7579tT12) {
                                                }
                                            }
                                        } catch (Throwable th48) {
                                            th = th48;
                                            str60 = str59;
                                            str56 = str61;
                                        }
                                    } catch (Throwable th49) {
                                        th = th49;
                                        str60 = str59;
                                        str56 = str61;
                                        c4536hI07 = c4536hI08;
                                        enumC7579tT8 = enumC7579tT10;
                                        atomicReference8 = atomicReference9;
                                        ug112 = ug113;
                                        v4113 = v4112;
                                        str55 = str58;
                                        str54 = str60;
                                        str53 = str57;
                                        set2 = set3;
                                        context8 = context9;
                                        c7294sK02 = c7294sK03;
                                        z718 = z719;
                                        a4 = LX2.a(th);
                                        enumC7579tT11 = enumC7579tT8;
                                        z9 = z6;
                                        atomicReference10 = atomicReference8;
                                        z7111 = z718;
                                        context11 = context8;
                                        c4536hI09 = c4536hI07;
                                        ug115 = ug112;
                                        v4115 = v4113;
                                        c7294sK03 = c7294sK02;
                                        str66 = str53;
                                        Set set142222 = set2;
                                        str67 = str42;
                                        c0157Bm27 = c0157Bm26;
                                        str68 = str50;
                                        str69 = str49;
                                        str70 = str52;
                                        str71 = str56;
                                        str72 = str54;
                                        str73 = str55;
                                        set5 = set142222;
                                        if (SK1.b(a4)) {
                                        }
                                        interfaceC0439Ef0 = (InterfaceC0439Ef0) a4;
                                        ug116 = new UG1();
                                        ug116.N = "";
                                        str74 = str73;
                                        tg1 = new TG1();
                                        LV a142222 = AbstractC7349sY.a();
                                        C8973z21 c8973z212222 = new C8973z21(v4115, context11, c4536hI09, ug116, tg1, null);
                                        tg12 = tg1;
                                        v4116 = v4115;
                                        i21.o0 = v4116;
                                        i21.R = ug115;
                                        i21.S = str67;
                                        i21.T = str66;
                                        ug117 = ug115;
                                        context12 = context11;
                                        i21.U = context12;
                                        i21.V = z7111;
                                        i21.W = atomicReference10;
                                        i21.X = c4536hI09;
                                        i21.Y = c0157Bm27;
                                        i21.Z = str68;
                                        i21.a0 = str69;
                                        i21.b0 = str70;
                                        i21.c0 = str71;
                                        i21.d0 = str72;
                                        z7112 = z7111;
                                        i21.e0 = str74;
                                        str74 = str74;
                                        set8 = set6;
                                        i21.f0 = set8;
                                        set6 = set8;
                                        i21.g0 = interfaceC0439Ef0;
                                        i21.h0 = ug116;
                                        interfaceC0439Ef0 = interfaceC0439Ef0;
                                        i21.i0 = tg12;
                                        tg12 = tg12;
                                        i21.j0 = null;
                                        i21.k0 = null;
                                        z10 = z9;
                                        i21.m0 = z10;
                                        z9 = z10;
                                        i21.n0 = 19;
                                        h7 = KX2.h(a142222, c8973z212222, i21);
                                        enumC7579tT12 = enumC7579tT11;
                                        if (h7 != enumC7579tT12) {
                                        }
                                    }
                                } catch (Throwable th50) {
                                    th = th50;
                                    str60 = str59;
                                }
                            } catch (Throwable th51) {
                                th = th51;
                                str60 = str59;
                            }
                            if (h6 != enumC7579tT8) {
                                return enumC7579tT8;
                            }
                            z7110 = z719;
                            str63 = str57;
                            ug114 = ug113;
                            v4114 = v4112;
                            str64 = b;
                            vu12 = vu1;
                            str65 = str42;
                            str54 = str60;
                            context10 = context9;
                            interfaceC7329sT15 = interfaceC7329sT14;
                            atomicReference8 = atomicReference9;
                            try {
                                boolean booleanValue2 = ((Boolean) h6).booleanValue();
                                File file6 = W5.a;
                                EnumC2336Wl2 u = c4536hI07.u();
                                W5.c(str5 + ((u != null || (name = u.name()) == null) ? "none" : name.toLowerCase(Locale.ROOT)) + " remembered_promax=" + booleanValue2);
                                a4 = new D21(interfaceC7329sT15, str64, c4536hI07, booleanValue2, vu12);
                                enumC7579tT11 = enumC7579tT8;
                                str67 = str65;
                                c0157Bm27 = c0157Bm26;
                                z7111 = z7110;
                                z9 = z6;
                                atomicReference10 = atomicReference8;
                                set5 = set3;
                                c4536hI09 = c4536hI07;
                                context11 = context10;
                                str66 = str63;
                                ug115 = ug114;
                                v4115 = v4114;
                                str68 = str50;
                                str69 = str49;
                                str70 = str52;
                                str71 = str56;
                                str72 = str54;
                                str73 = str58;
                            } catch (Throwable th52) {
                                th = th52;
                                str42 = str65;
                                c7294sK02 = c7294sK03;
                                set2 = set3;
                                str55 = str58;
                                context8 = context10;
                                str53 = str63;
                                ug112 = ug114;
                                v4113 = v4114;
                                z718 = z7110;
                                a4 = LX2.a(th);
                                enumC7579tT11 = enumC7579tT8;
                                z9 = z6;
                                atomicReference10 = atomicReference8;
                                z7111 = z718;
                                context11 = context8;
                                c4536hI09 = c4536hI07;
                                ug115 = ug112;
                                v4115 = v4113;
                                c7294sK03 = c7294sK02;
                                str66 = str53;
                                Set set1422222 = set2;
                                str67 = str42;
                                c0157Bm27 = c0157Bm26;
                                str68 = str50;
                                str69 = str49;
                                str70 = str52;
                                str71 = str56;
                                str72 = str54;
                                str73 = str55;
                                set5 = set1422222;
                                if (SK1.b(a4)) {
                                }
                                interfaceC0439Ef0 = (InterfaceC0439Ef0) a4;
                                ug116 = new UG1();
                                ug116.N = "";
                                str74 = str73;
                                tg1 = new TG1();
                                LV a1422222 = AbstractC7349sY.a();
                                C8973z21 c8973z2122222 = new C8973z21(v4115, context11, c4536hI09, ug116, tg1, null);
                                tg12 = tg1;
                                v4116 = v4115;
                                i21.o0 = v4116;
                                i21.R = ug115;
                                i21.S = str67;
                                i21.T = str66;
                                ug117 = ug115;
                                context12 = context11;
                                i21.U = context12;
                                i21.V = z7111;
                                i21.W = atomicReference10;
                                i21.X = c4536hI09;
                                i21.Y = c0157Bm27;
                                i21.Z = str68;
                                i21.a0 = str69;
                                i21.b0 = str70;
                                i21.c0 = str71;
                                i21.d0 = str72;
                                z7112 = z7111;
                                i21.e0 = str74;
                                str74 = str74;
                                set8 = set6;
                                i21.f0 = set8;
                                set6 = set8;
                                i21.g0 = interfaceC0439Ef0;
                                i21.h0 = ug116;
                                interfaceC0439Ef0 = interfaceC0439Ef0;
                                i21.i0 = tg12;
                                tg12 = tg12;
                                i21.j0 = null;
                                i21.k0 = null;
                                z10 = z9;
                                i21.m0 = z10;
                                z9 = z10;
                                i21.n0 = 19;
                                h7 = KX2.h(a1422222, c8973z2122222, i21);
                                enumC7579tT12 = enumC7579tT11;
                                if (h7 != enumC7579tT12) {
                                }
                            }
                            if (SK1.b(a4)) {
                                set6 = set5;
                            } else {
                                set6 = set5;
                                a4 = c7294sK03;
                            }
                            interfaceC0439Ef0 = (InterfaceC0439Ef0) a4;
                            ug116 = new UG1();
                            ug116.N = "";
                            str74 = str73;
                            tg1 = new TG1();
                            LV a14222222 = AbstractC7349sY.a();
                            C8973z21 c8973z21222222 = new C8973z21(v4115, context11, c4536hI09, ug116, tg1, null);
                            tg12 = tg1;
                            v4116 = v4115;
                            i21.o0 = v4116;
                            i21.R = ug115;
                            i21.S = str67;
                            i21.T = str66;
                            ug117 = ug115;
                            context12 = context11;
                            i21.U = context12;
                            i21.V = z7111;
                            i21.W = atomicReference10;
                            i21.X = c4536hI09;
                            i21.Y = c0157Bm27;
                            i21.Z = str68;
                            i21.a0 = str69;
                            i21.b0 = str70;
                            i21.c0 = str71;
                            i21.d0 = str72;
                            z7112 = z7111;
                            i21.e0 = str74;
                            str74 = str74;
                            set8 = set6;
                            i21.f0 = set8;
                            set6 = set8;
                            i21.g0 = interfaceC0439Ef0;
                            i21.h0 = ug116;
                            interfaceC0439Ef0 = interfaceC0439Ef0;
                            i21.i0 = tg12;
                            tg12 = tg12;
                            i21.j0 = null;
                            i21.k0 = null;
                            z10 = z9;
                            i21.m0 = z10;
                            z9 = z10;
                            i21.n0 = 19;
                            h7 = KX2.h(a14222222, c8973z21222222, i21);
                            enumC7579tT12 = enumC7579tT11;
                            if (h7 != enumC7579tT12) {
                                return enumC7579tT12;
                            }
                            ug118 = ug117;
                            c4536hI010 = c4536hI09;
                            ug119 = ug116;
                            set7 = set6;
                            atomicReference11 = atomicReference10;
                            interfaceC0439Ef02 = interfaceC0439Ef0;
                            z7113 = z7112;
                            context13 = context12;
                            c0157Bm28 = c0157Bm27;
                            tg13 = tg12;
                            v4117 = v4116;
                            str75 = str74;
                            try {
                                a5 = (EnumC4457gz0) h7;
                            } catch (Throwable th53) {
                                th = th53;
                                a5 = LX2.a(th);
                                enumC7579tT13 = enumC7579tT12;
                                String str12222 = str69;
                                String str12322 = str71;
                                atomicReference12 = atomicReference11;
                                set9 = set7;
                                c0157Bm29 = c0157Bm28;
                                ug120 = ug118;
                                serializable = a5;
                                v4118 = v4117;
                                interfaceC0439Ef03 = interfaceC0439Ef02;
                                tg14 = tg13;
                                context14 = context13;
                                str76 = str72;
                                c4536hI011 = c4536hI010;
                                str77 = str75;
                                UG1 ug12622 = ug119;
                                str78 = str68;
                                String str12422 = str70;
                                z7114 = z7113;
                                a6 = SK1.a(serializable);
                                if (SK1.b(serializable)) {
                                }
                                enumC4457gz0 = (EnumC4457gz0) serializable;
                                if (enumC4457gz0 == null) {
                                }
                                enumC4457gz02 = enumC4457gz0;
                                if (a6 == null) {
                                }
                                if (tg14.N <= 0) {
                                }
                                enumC7579tT14 = enumC7579tT13;
                                context15 = context14;
                                str82 = str81;
                                str83 = str77;
                                v4119 = v4118;
                                str84 = str80;
                                c0157Bm210 = c0157Bm29;
                                atomicReference13 = atomicReference12;
                                set10 = set9;
                                str85 = str76;
                                interfaceC0439Ef04 = interfaceC0439Ef03;
                                enumC4457gz03 = enumC4457gz02;
                                z11 = z9;
                                ug121 = ug120;
                                z7115 = z7114;
                                str86 = str79;
                                AtomicInteger atomicInteger22 = AbstractC8766yD0.a;
                                String str12522 = str83;
                                String str12622 = str85;
                                String str12722 = str86;
                                String str12822 = str84;
                                AbstractC8766yD0.c("t0.5", "pre-socket-done reconnect=" + i21.q0);
                                if (!i21.p0.i2) {
                                }
                                return C0589Fq2.a;
                            }
                            enumC7579tT13 = enumC7579tT12;
                            String str122222 = str69;
                            String str123222 = str71;
                            atomicReference12 = atomicReference11;
                            set9 = set7;
                            c0157Bm29 = c0157Bm28;
                            ug120 = ug118;
                            serializable = a5;
                            v4118 = v4117;
                            interfaceC0439Ef03 = interfaceC0439Ef02;
                            tg14 = tg13;
                            context14 = context13;
                            str76 = str72;
                            c4536hI011 = c4536hI010;
                            str77 = str75;
                            UG1 ug126222 = ug119;
                            str78 = str68;
                            String str124222 = str70;
                            z7114 = z7113;
                            a6 = SK1.a(serializable);
                            if (SK1.b(serializable)) {
                                serializable = null;
                            }
                            enumC4457gz0 = (EnumC4457gz0) serializable;
                            if (enumC4457gz0 == null) {
                                enumC4457gz0 = EnumC4457gz0.N;
                            }
                            enumC4457gz02 = enumC4457gz0;
                            if (a6 == null) {
                                File file7 = W5.a;
                                String simpleName = a6.getClass().getSimpleName();
                                str79 = str123222;
                                str80 = str124222;
                                AbstractC8195vw.v("[intimacy] level UNREADABLE — running friendly (", simpleName, ")");
                                str81 = str122222;
                            } else {
                                str79 = str123222;
                                str80 = str124222;
                                File file8 = W5.a;
                                str81 = str122222;
                                W5.c("[intimacy] session level=" + enumC4457gz02.a() + ug126222.N);
                            }
                            if (tg14.N <= 0 && !i21.q0) {
                                LV a16 = AbstractC7349sY.a();
                                F21 f21 = new F21(i21.p0, tg14, null);
                                i21.o0 = v4118;
                                i21.R = ug120;
                                i21.S = str67;
                                i21.T = str66;
                                i21.U = context14;
                                i21.V = z7114;
                                i21.W = atomicReference12;
                                i21.X = c4536hI011;
                                i21.Y = c0157Bm29;
                                i21.Z = str78;
                                String str129 = str81;
                                i21.a0 = str129;
                                String str130 = str80;
                                i21.b0 = str130;
                                String str131 = str79;
                                i21.c0 = str131;
                                v4120 = v4118;
                                i21.d0 = str76;
                                i21.e0 = str77;
                                i21.f0 = set9;
                                i21.g0 = interfaceC0439Ef03;
                                i21.h0 = enumC4457gz02;
                                i21.i0 = null;
                                i21.j0 = null;
                                i21.k0 = null;
                                boolean z18 = z9;
                                i21.m0 = z18;
                                i21.n0 = 20;
                                h8 = KX2.h(a16, f21, i21);
                                enumC7579tT15 = enumC7579tT13;
                                if (h8 == enumC7579tT15) {
                                    return enumC7579tT15;
                                }
                                str87 = str129;
                                atomicReference14 = atomicReference12;
                                c0157Bm211 = c0157Bm29;
                                str88 = str130;
                                str89 = str77;
                                str90 = str67;
                                str91 = str131;
                                z7115 = z7114;
                                c4536hI012 = c4536hI011;
                                str92 = str78;
                                set11 = set9;
                                str93 = str66;
                                str94 = str76;
                                ug122 = ug120;
                                z11 = z18;
                                enumC4457gz04 = enumC4457gz02;
                                context16 = context14;
                                interfaceC0439Ef05 = interfaceC0439Ef03;
                                if (((Boolean) h8).booleanValue()) {
                                    enumC4457gz05 = enumC4457gz04;
                                    interfaceC0439Ef07 = interfaceC0439Ef05;
                                    set13 = set11;
                                } else {
                                    MayaForegroundService mayaForegroundService30 = i21.p0;
                                    enumC4457gz05 = enumC4457gz04;
                                    List list = AbstractC4708hz0.a;
                                    interfaceC0439Ef07 = interfaceC0439Ef05;
                                    set13 = set11;
                                    mayaForegroundService30.F2(new QC(true, "[app] 18+ was switched off by a safety check. If you are an adult, turn it on again in Settings → Secret settings."));
                                }
                                enumC7579tT14 = enumC7579tT15;
                                str82 = str87;
                                str78 = str92;
                                c4536hI011 = c4536hI012;
                                context15 = context16;
                                ug121 = ug122;
                                v4119 = v4120;
                                enumC4457gz03 = enumC4457gz05;
                                str83 = str89;
                                str86 = str91;
                                c0157Bm210 = c0157Bm211;
                                str67 = str90;
                                set10 = set13;
                                str85 = str94;
                                str66 = str93;
                                interfaceC0439Ef04 = interfaceC0439Ef07;
                                AtomicReference atomicReference17 = atomicReference14;
                                str84 = str88;
                                atomicReference13 = atomicReference17;
                                AtomicInteger atomicInteger222 = AbstractC8766yD0.a;
                                String str125222 = str83;
                                String str126222 = str85;
                                String str127222 = str86;
                                String str128222 = str84;
                                AbstractC8766yD0.c("t0.5", "pre-socket-done reconnect=" + i21.q0);
                                if (!i21.p0.i2) {
                                }
                                return C0589Fq2.a;
                            }
                            enumC7579tT14 = enumC7579tT13;
                            context15 = context14;
                            str82 = str81;
                            str83 = str77;
                            v4119 = v4118;
                            str84 = str80;
                            c0157Bm210 = c0157Bm29;
                            atomicReference13 = atomicReference12;
                            set10 = set9;
                            str85 = str76;
                            interfaceC0439Ef04 = interfaceC0439Ef03;
                            enumC4457gz03 = enumC4457gz02;
                            z11 = z9;
                            ug121 = ug120;
                            z7115 = z7114;
                            str86 = str79;
                            AtomicInteger atomicInteger2222 = AbstractC8766yD0.a;
                            String str1252222 = str83;
                            String str1262222 = str85;
                            String str1272222 = str86;
                            String str1282222 = str84;
                            AbstractC8766yD0.c("t0.5", "pre-socket-done reconnect=" + i21.q0);
                            if (!i21.p0.i2 || i21.p0.O != null) {
                                return C0589Fq2.a;
                            }
                            List list2 = U41.R0;
                            YJ0 a17 = S03.a(v4119);
                            YJ0 yj03 = i21.p0.o2;
                            boolean z19 = yj03 == null || yj03 == a17;
                            if (!i21.q0 || i21.p0.j2 == null || z19) {
                                yj0 = a17;
                            } else {
                                File file9 = W5.a;
                                YJ0 yj04 = i21.p0.o2;
                                yj0 = a17;
                                IB0.l("LIVE handle dropped reason=engine-changed ", yj04 != null ? yj04.name() : null, " -> ", a17.name());
                                i21.p0.j2 = null;
                            }
                            MayaForegroundService mayaForegroundService31 = i21.p0;
                            boolean z20 = i21.q0;
                            boolean z21 = str67.length() > 0;
                            i21.o0 = v4119;
                            i21.R = ug121;
                            i21.S = str67;
                            i21.T = str66;
                            i21.U = context15;
                            i21.V = z7115;
                            i21.W = atomicReference13;
                            i21.X = c4536hI011;
                            i21.Y = c0157Bm210;
                            i21.Z = str78;
                            i21.a0 = str82;
                            i21.b0 = str1282222;
                            V41 v4124 = v4119;
                            i21.c0 = str1272222;
                            i21.d0 = str1262222;
                            i21.e0 = str1252222;
                            i21.f0 = set10;
                            i21.g0 = interfaceC0439Ef04;
                            i21.h0 = enumC4457gz03;
                            YJ0 yj05 = yj0;
                            i21.i0 = yj05;
                            Context context18 = context15;
                            i21.j0 = null;
                            i21.k0 = null;
                            i21.m0 = z11;
                            i21.n0 = 21;
                            t0 = MayaForegroundService.t0(mayaForegroundService31, z20, z21, i21);
                            EnumC7579tT enumC7579tT18 = enumC7579tT14;
                            if (t0 == enumC7579tT18) {
                                return enumC7579tT18;
                            }
                            str95 = str82;
                            str96 = str78;
                            str97 = str66;
                            str98 = str67;
                            atomicReference15 = atomicReference13;
                            c4536hI013 = c4536hI011;
                            str99 = str1282222;
                            z7116 = z7115;
                            interfaceC0439Ef06 = interfaceC0439Ef04;
                            set12 = set10;
                            str100 = str1252222;
                            str101 = str1262222;
                            str102 = str1272222;
                            context17 = context18;
                            ug123 = ug121;
                            c0157Bm212 = c0157Bm210;
                            yj02 = yj05;
                            v4121 = v4124;
                            x7 = (X7) t0;
                            i21.p0.l4 = c0157Bm212;
                            MayaForegroundService mayaForegroundService32 = i21.p0;
                            WW0 ww05 = mayaForegroundService32.F3;
                            EnumC0392Dt1 enumC0392Dt14 = mayaForegroundService32.J2;
                            if (!i21.r0) {
                                str102 = "";
                            } else if (str102 == null) {
                                str102 = z7116.i(AbstractC2396Xa2.p(str99) ^ true ? 15 : 40);
                            }
                            String str132 = str102;
                            String str133 = !i21.q0 ? i21.p0.j2 : null;
                            i21.p0.H2 = str133 == null;
                            C2172Uw2 c2172Uw22 = C2172Uw2.a;
                            String s3 = C2172Uw2.s();
                            String b1 = MayaForegroundService.b1(i21.p0);
                            if (i21.r0) {
                                ug124 = ug123;
                                str103 = "";
                            } else {
                                C6909qm2 c6909qm2 = C6909qm2.a;
                                ug124 = ug123;
                                String c = C6909qm2.c("appLockPrivateSession", new C1727Qp1[0]);
                                str103 = c != null ? AbstractC5894mj.s("\n\n", AbstractC1564Pa2.s0(c).toString()) : null;
                                if (str103 == null) {
                                    str103 = "";
                                }
                            }
                            String j5 = AbstractC3830eU.j(s3, b1, str103);
                            String k3 = B02.g.i(i21.p0.getApplicationContext()).k();
                            if (x7 == null) {
                                MayaForegroundService.i(i21.p0);
                            }
                            EnumC4457gz0 enumC4457gz06 = !i21.r0 ? EnumC4457gz0.N : enumC4457gz03;
                            boolean z22 = i21.r0;
                            MayaForegroundService mayaForegroundService33 = i21.p0;
                            Z71 z7117 = z7116;
                            U41 u413 = new U41(context17, v4121, str98, c0157Bm212, ww05, enumC0392Dt14, str97, str132, str95, new C2824aT(z22, mayaForegroundService33, v4121, 5), new C2824aT(mayaForegroundService33, atomicReference15, z22, 6), str133, new C3783eI0(c4536hI013, 1), j5, k3, str100, set12, interfaceC0439Ef06, str99, new C2824aT(z22, c4536hI013, str101, 7), str96, new C6343oW0(mayaForegroundService33, 24), new LW0(mayaForegroundService33, 24), enumC4457gz06, z22, yj02, x7);
                            u413.a0();
                            mayaForegroundService32.O = u413;
                            i21.p0.S2 = yj02;
                            MayaForegroundService mayaForegroundService34 = i21.p0;
                            YJ0 yj06 = YJ0.FAST;
                            mayaForegroundService34.p2 = !v4121.s0.equals("gemini-3.8-live") ? YJ0.LIVE_38 : v4121.q0 ? YJ0.CONVERSATION : YJ0.FAST;
                            i21.p0.T2 = true;
                            MayaForegroundService mayaForegroundService35 = i21.p0;
                            Context applicationContext6 = mayaForegroundService35.getApplicationContext();
                            str104 = v4121.b0;
                            UU1 uu13 = IW1.g;
                            if (str104 == null) {
                                str104 = "hinglish";
                            }
                            uu13.getClass();
                            g2 = UU1.g(str104);
                            str105 = g2.c;
                            str106 = g2.g;
                            if (str106 != null || AbstractC2396Xa2.p(str106)) {
                                str106 = "hi-IN";
                                if (!g2.e) {
                                    if (str105 != null) {
                                        break;
                                    }
                                }
                            }
                            str105 = str106;
                            if (AbstractC6177nr0.g(!str105.equalsIgnoreCase("en-IN") ? Collections.singletonList("en-IN") : TK.m(str105, "en-IN"))) {
                                if (!C0767Hj0.X) {
                                    boolean z23 = HunterSttNative.INSTANCE.getAvailable() && C3923er0.o.g(applicationContext6);
                                    z12 = true;
                                    if (z23) {
                                        C0767Hj0.X = true;
                                        break;
                                    }
                                } else {
                                    z12 = true;
                                }
                                mayaForegroundService35.U2 = z12;
                                MayaForegroundService mayaForegroundService36 = i21.p0;
                                e = x7 != null ? x7.e() : null;
                                if (e == null) {
                                    e = "";
                                }
                                mayaForegroundService36.V2 = e;
                                MayaForegroundService mayaForegroundService37 = i21.p0;
                                String str134 = v4121.b0;
                                uu13.getClass();
                                mayaForegroundService37.l3 = UU1.g(str134);
                                MayaForegroundService.g1(i21.p0);
                                if (i21.p0.t0 && (u412 = (mayaForegroundService4 = i21.p0).O) != null) {
                                    mayaForegroundService4.r1(u412);
                                }
                                if (x7 != null && !i21.q0 && (u41 = (mayaForegroundService3 = i21.p0).O) != null) {
                                    MayaForegroundService.S(mayaForegroundService3, u41, x7, v4121.h);
                                }
                                as10 = i21.p0.N;
                                KX2.d(as10, AbstractC7349sY.a(), 0, new C6474p21(z7117, null), 2);
                                as11 = i21.p0.N;
                                KX2.d(as11, null, 0, new C6724q21(ug124, i21.p0, v4121, c4536hI013, null), 3);
                                MayaForegroundService.f1(i21.p0);
                                MayaForegroundService.d1(i21.p0, v4121.b0);
                                MayaForegroundService.e1(i21.p0);
                                i21.p0.E2();
                                as12 = i21.p0.N;
                                KX2.d(as12, null, 0, new C6973r21(i21.p0, null), 3);
                                InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
                                MayaNotificationListener.N = new C6343oW0(i21.p0, 25);
                                as13 = i21.p0.N;
                                KX2.d(as13, null, 0, new C7223s21(i21.p0, null), 3);
                                c1727Qp1 = i21.p0.u2;
                                if (c1727Qp1 != null) {
                                    MayaForegroundService mayaForegroundService38 = i21.p0;
                                    String str135 = (String) c1727Qp1.a();
                                    String str136 = (String) c1727Qp1.b();
                                    mayaForegroundService38.u2 = null;
                                    as17 = mayaForegroundService38.N;
                                    r6 = 0;
                                    KX2.d(as17, null, 0, new C7473t21(mayaForegroundService38, str135, str136, null), 3);
                                } else {
                                    r6 = 0;
                                }
                                str107 = i21.p0.K2;
                                if (str107 != null) {
                                    MayaForegroundService mayaForegroundService39 = i21.p0;
                                    mayaForegroundService39.K2 = r6;
                                    as16 = mayaForegroundService39.N;
                                    r5 = 0;
                                    KX2.d(as16, r6, 0, new C7723u21(r6, mayaForegroundService39, str107), 3);
                                } else {
                                    r5 = 0;
                                }
                                z13 = i21.p0.e0;
                                if (z13) {
                                    i21.p0.e0 = r5;
                                    as15 = i21.p0.N;
                                    KX2.d(as15, null, r5, new C7973v21(i21.p0, null), 3);
                                }
                                z14 = i21.p0.n0;
                                if (z14) {
                                    i21.p0.n0 = r5;
                                    as14 = i21.p0.N;
                                    KX2.d(as14, null, r5, new C8223w21(i21.p0, null), 3);
                                }
                                return C0589Fq2.a;
                            }
                            z12 = false;
                            mayaForegroundService35.U2 = z12;
                            MayaForegroundService mayaForegroundService362 = i21.p0;
                            if (x7 != null) {
                            }
                            if (e == null) {
                            }
                            mayaForegroundService362.V2 = e;
                            MayaForegroundService mayaForegroundService372 = i21.p0;
                            String str1342 = v4121.b0;
                            uu13.getClass();
                            mayaForegroundService372.l3 = UU1.g(str1342);
                            MayaForegroundService.g1(i21.p0);
                            if (i21.p0.t0) {
                                mayaForegroundService4.r1(u412);
                            }
                            if (x7 != null) {
                                MayaForegroundService.S(mayaForegroundService3, u41, x7, v4121.h);
                            }
                            as10 = i21.p0.N;
                            KX2.d(as10, AbstractC7349sY.a(), 0, new C6474p21(z7117, null), 2);
                            as11 = i21.p0.N;
                            KX2.d(as11, null, 0, new C6724q21(ug124, i21.p0, v4121, c4536hI013, null), 3);
                            MayaForegroundService.f1(i21.p0);
                            MayaForegroundService.d1(i21.p0, v4121.b0);
                            MayaForegroundService.e1(i21.p0);
                            i21.p0.E2();
                            as12 = i21.p0.N;
                            KX2.d(as12, null, 0, new C6973r21(i21.p0, null), 3);
                            InterfaceC0543Ff0 interfaceC0543Ff02 = MayaNotificationListener.N;
                            MayaNotificationListener.N = new C6343oW0(i21.p0, 25);
                            as13 = i21.p0.N;
                            KX2.d(as13, null, 0, new C7223s21(i21.p0, null), 3);
                            c1727Qp1 = i21.p0.u2;
                            if (c1727Qp1 != null) {
                            }
                            str107 = i21.p0.K2;
                            if (str107 != null) {
                            }
                            z13 = i21.p0.e0;
                            if (z13) {
                            }
                            z14 = i21.p0.n0;
                            if (z14) {
                            }
                            return C0589Fq2.a;
                        }
                        LV a18 = AbstractC7349sY.a();
                        C21 c21 = new C21(context3, null);
                        interfaceC7329sT7 = interfaceC7329sT18;
                        i21.o0 = interfaceC7329sT7;
                        i21.R = v416;
                        UG1 ug127 = ug15;
                        i21.S = ug127;
                        String str137 = str10;
                        i21.T = str137;
                        String str138 = str11;
                        i21.U = str138;
                        i21.V = context3;
                        Z71 z7118 = z713;
                        i21.W = z7118;
                        AtomicReference atomicReference18 = atomicReference3;
                        i21.X = atomicReference18;
                        c4536hI03 = c4536hI02;
                        i21.Y = c4536hI03;
                        Context context19 = context3;
                        i21.Z = c0157Bm22;
                        i21.a0 = str12;
                        i21.b0 = l2;
                        i21.c0 = str14;
                        i21.d0 = null;
                        i21.m0 = s;
                        i21.n0 = 14;
                        h3 = KX2.h(a18, c21, i21);
                        enumC7579tT2 = enumC7579tT17;
                        if (h3 == enumC7579tT2) {
                            return enumC7579tT2;
                        }
                        c0157Bm23 = c0157Bm22;
                        v417 = v416;
                        ug16 = ug127;
                        atomicReference4 = atomicReference18;
                        context4 = context19;
                        str15 = str138;
                        z714 = z7118;
                        str16 = str137;
                        str34 = (String) h3;
                        if (str34 == null && (!AbstractC2396Xa2.p(str34))) {
                            enumC7579tT3 = enumC7579tT2;
                            interfaceC7329sT8 = interfaceC7329sT7;
                            str18 = str12;
                            str21 = str14;
                            str22 = str34;
                        } else {
                            enumC7579tT3 = enumC7579tT2;
                            interfaceC7329sT8 = interfaceC7329sT7;
                            str18 = str12;
                            str21 = str14;
                            str22 = null;
                        }
                        V41 v4125 = v417;
                        z2 = s;
                        ug17 = ug16;
                        str19 = str16;
                        context5 = context4;
                        atomicReference5 = atomicReference4;
                        c0157Bm24 = c0157Bm23;
                        str17 = l2;
                        v418 = v4125;
                        String str139 = str15;
                        z715 = z714;
                        c4536hI04 = c4536hI03;
                        str20 = str139;
                        as9 = i21.p0.N;
                        str24 = str22;
                        str25 = str21;
                        str26 = str17;
                        str27 = str18;
                        KX2.d(as9, AbstractC7349sY.a(), 0, new C5474l21(context5, null), 2);
                        LV a122 = AbstractC7349sY.a();
                        C8723y21 c8723y212 = new C8723y21(context5, v418, null);
                        i21.o0 = interfaceC7329sT8;
                        i21.R = v418;
                        i21.S = ug17;
                        i21.T = str19;
                        i21.U = str20;
                        i21.V = context5;
                        i21.W = z715;
                        i21.X = atomicReference5;
                        i21.Y = c4536hI04;
                        i21.Z = c0157Bm24;
                        str30 = str27;
                        i21.a0 = str30;
                        str29 = str26;
                        i21.b0 = str29;
                        str28 = str25;
                        i21.c0 = str28;
                        interfaceC7329sT9 = interfaceC7329sT8;
                        i21.d0 = str24;
                        str24 = str24;
                        z3 = z2;
                        i21.m0 = z3;
                        z2 = z3;
                        i21.n0 = 15;
                        h4 = KX2.h(a122, c8723y212, i21);
                        enumC7579tT4 = enumC7579tT3;
                        if (h4 == enumC7579tT4) {
                        }
                    }
                    ug15 = ug14;
                    c0157Bm22 = c0157Bm2;
                    context3 = context2;
                    c4536hI02 = c4536hI0;
                    str10 = str8;
                    str11 = str9;
                    atomicReference3 = atomicReference2;
                    z713 = z712;
                    v416 = v415;
                    if (i21.p0.t1) {
                    }
                    str12 = n2;
                    if (!i21.q0) {
                        as = i21.p0.N;
                        KX2.d(as, null, 0, new C5224k21(i21.p0, null), 3);
                    }
                    l2 = (i21.q0 || i21.r0) ? "" : MayaForegroundService.l(i21.p0, v416.h);
                    if (!i21.q0) {
                    }
                    if (!i21.q0) {
                    }
                    s = c4536hI02.s();
                    if (i21.r0) {
                    }
                    str14 = str13;
                    if (!i21.r0) {
                    }
                } else {
                    interfaceC7329sT2 = interfaceC7329sT;
                    v41 = v4122;
                    long j32 = MayaForegroundService.S6;
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (C4536hI0.w.r(this.p0.getApplicationContext()).s()) {
                    }
                    ug1 = new UG1();
                    ug1.N = KX2.b(interfaceC7329sT2, null, new A21(this.p0, null), 3);
                    C5744m71 c5744m712 = C2586Yw0.a;
                    if (!C2586Yw0.a()) {
                    }
                    if (C2586Yw0.a()) {
                    }
                    if (!AbstractC2396Xa2.p(str)) {
                    }
                    C3160bo0 c3160bo022 = MayaForegroundService.p5;
                    C3160bo0.f();
                    Map map5 = GD1.a;
                    if (!(!GD1.a.isEmpty())) {
                    }
                    C4536hI0 r42 = C4536hI0.w.r(this.p0.getApplicationContext());
                    this.o0 = interfaceC7329sT2;
                    this.R = v41;
                    this.S = ug1;
                    this.T = str;
                    this.n0 = 10;
                    n = r42.n(this);
                    if (n == enumC7579tT16) {
                    }
                    if (((Boolean) n).booleanValue()) {
                    }
                }
                break;
            case 1:
                interfaceC7329sT = (InterfaceC7329sT) this.o0;
                LX2.c(obj);
                i = obj;
                V41 v41222 = (V41) i;
                MayaForegroundService mayaForegroundService52 = this.p0;
                v41222.getClass();
                mayaForegroundService52.c0 = true;
                this.p0.U = 2.0f;
                this.p0.V = 95;
                this.p0.L2 = v41222.d() * 1000;
                MayaForegroundService.y6.i(Boolean.FALSE);
                if (this.q0) {
                }
                break;
            case 2:
                v412 = (V41) this.R;
                interfaceC7329sT3 = (InterfaceC7329sT) this.o0;
                LX2.c(obj);
                i1 = obj;
                if (!((Boolean) i1).booleanValue()) {
                }
                break;
            case 3:
                str = this.T;
                ug1 = (UG1) this.S;
                v41 = (V41) this.R;
                interfaceC7329sT2 = (InterfaceC7329sT) this.o0;
                LX2.c(obj);
                J = obj;
                abstractC5032jH0 = (AbstractC5032jH0) J;
                if (abstractC5032jH0 instanceof ZG0) {
                    break;
                }
                if (!(!(abstractC5032jH0 instanceof ZG0) || (abstractC5032jH0 instanceof C4281gH0))) {
                }
                if (abstractC5032jH0 instanceof ZG0) {
                    break;
                }
                if (!(abstractC5032jH0 instanceof ZG0) || (abstractC5032jH0 instanceof C4281gH0)) {
                }
                break;
            case 4:
                AbstractC5032jH0 abstractC5032jH02 = (AbstractC5032jH0) this.U;
                String str140 = this.T;
                UG1 ug128 = (UG1) this.S;
                V41 v4126 = (V41) this.R;
                InterfaceC7329sT interfaceC7329sT19 = (InterfaceC7329sT) this.o0;
                LX2.c(obj);
                g = obj;
                abstractC5032jH0 = abstractC5032jH02;
                str = str140;
                interfaceC7329sT4 = interfaceC7329sT19;
                ug12 = ug128;
                v41 = v4126;
                longValue = ((Number) g).longValue();
                if (!this.p0.i2) {
                }
                break;
            case 5:
                j = this.l0;
                str = this.T;
                ug12 = (UG1) this.S;
                V41 v4127 = (V41) this.R;
                InterfaceC7329sT interfaceC7329sT20 = (InterfaceC7329sT) this.o0;
                LX2.c(obj);
                interfaceC7329sT5 = interfaceC7329sT20;
                v413 = v4127;
                q = obj;
                str2 = (String) q;
                q13 q13Var22 = q13.Q;
                Context applicationContext22 = this.p0.getApplicationContext();
                this.o0 = interfaceC7329sT5;
                this.R = v413;
                this.S = ug12;
                this.T = str;
                interfaceC1974Sz0 = null;
                this.U = null;
                this.l0 = j;
                this.n0 = 6;
                f = q13Var22.f(this, applicationContext22, str2);
                if (f == enumC7579tT16) {
                }
                abstractC5032jH0 = (AbstractC5032jH0) f;
                NL nl22 = new NL(interfaceC1974Sz0);
                nl22.h0(abstractC5032jH0);
                ug12.N = nl22;
                long j422 = j;
                ug1 = ug12;
                v41 = v413;
                interfaceC7329sT2 = interfaceC7329sT5;
                longValue = j422;
                File file222 = W5.a;
                if (abstractC5032jH0 instanceof ZG0) {
                }
                W5.c("LEASE start asked again online_after_ms=" + longValue + " ok=" + (!(abstractC5032jH0 instanceof ZG0) || (abstractC5032jH0 instanceof C4281gH0)));
                if (!(abstractC5032jH0 instanceof ZG0) || (abstractC5032jH0 instanceof C4281gH0)) {
                }
                break;
            case 6:
                j = this.l0;
                str = this.T;
                ug12 = (UG1) this.S;
                V41 v4128 = (V41) this.R;
                InterfaceC7329sT interfaceC7329sT21 = (InterfaceC7329sT) this.o0;
                LX2.c(obj);
                interfaceC7329sT5 = interfaceC7329sT21;
                interfaceC1974Sz0 = null;
                v413 = v4128;
                f = obj;
                abstractC5032jH0 = (AbstractC5032jH0) f;
                NL nl222 = new NL(interfaceC1974Sz0);
                nl222.h0(abstractC5032jH0);
                ug12.N = nl222;
                long j4222 = j;
                ug1 = ug12;
                v41 = v413;
                interfaceC7329sT2 = interfaceC7329sT5;
                longValue = j4222;
                File file2222 = W5.a;
                if (abstractC5032jH0 instanceof ZG0) {
                }
                W5.c("LEASE start asked again online_after_ms=" + longValue + " ok=" + (!(abstractC5032jH0 instanceof ZG0) || (abstractC5032jH0 instanceof C4281gH0)));
                if (!(abstractC5032jH0 instanceof ZG0) || (abstractC5032jH0 instanceof C4281gH0)) {
                }
                break;
            case 7:
                str = this.T;
                ug1 = (UG1) this.S;
                v41 = (V41) this.R;
                interfaceC7329sT2 = (InterfaceC7329sT) this.o0;
                LX2.c(obj);
                h = obj;
                MayaForegroundService mayaForegroundService82 = this.p0;
                this.o0 = interfaceC7329sT2;
                this.R = v41;
                this.S = ug1;
                this.T = str;
                this.n0 = 8;
                W = MayaForegroundService.W(mayaForegroundService82, (AbstractC2482Xw0) h, this);
                if (W == enumC7579tT16) {
                }
                C1727Qp1 c1727Qp122 = (C1727Qp1) W;
                abstractC2482Xw0 = (AbstractC2482Xw0) c1727Qp122.N;
                boolean booleanValue3 = ((Boolean) c1727Qp122.O).booleanValue();
                if (abstractC2482Xw0 instanceof C2378Ww0) {
                }
                if (!AbstractC2396Xa2.p(str)) {
                }
                C3160bo0 c3160bo0222 = MayaForegroundService.p5;
                C3160bo0.f();
                Map map52 = GD1.a;
                if (!(!GD1.a.isEmpty())) {
                }
                C4536hI0 r422 = C4536hI0.w.r(this.p0.getApplicationContext());
                this.o0 = interfaceC7329sT2;
                this.R = v41;
                this.S = ug1;
                this.T = str;
                this.n0 = 10;
                n = r422.n(this);
                if (n == enumC7579tT16) {
                }
                if (((Boolean) n).booleanValue()) {
                }
                break;
            case 8:
                str = this.T;
                ug1 = (UG1) this.S;
                v41 = (V41) this.R;
                interfaceC7329sT2 = (InterfaceC7329sT) this.o0;
                LX2.c(obj);
                W = obj;
                C1727Qp1 c1727Qp1222 = (C1727Qp1) W;
                abstractC2482Xw0 = (AbstractC2482Xw0) c1727Qp1222.N;
                boolean booleanValue32 = ((Boolean) c1727Qp1222.O).booleanValue();
                if (abstractC2482Xw0 instanceof C2378Ww0) {
                }
                if (!AbstractC2396Xa2.p(str)) {
                }
                C3160bo0 c3160bo02222 = MayaForegroundService.p5;
                C3160bo0.f();
                Map map522 = GD1.a;
                if (!(!GD1.a.isEmpty())) {
                }
                C4536hI0 r4222 = C4536hI0.w.r(this.p0.getApplicationContext());
                this.o0 = interfaceC7329sT2;
                this.R = v41;
                this.S = ug1;
                this.T = str;
                this.n0 = 10;
                n = r4222.n(this);
                if (n == enumC7579tT16) {
                }
                if (((Boolean) n).booleanValue()) {
                }
                break;
            case 9:
                str = this.T;
                ug1 = (UG1) this.S;
                v41 = (V41) this.R;
                interfaceC7329sT2 = (InterfaceC7329sT) this.o0;
                LX2.c(obj);
                Map map22 = GD1.a;
                if (!(!GD1.a.isEmpty())) {
                }
                C4536hI0 r42222 = C4536hI0.w.r(this.p0.getApplicationContext());
                this.o0 = interfaceC7329sT2;
                this.R = v41;
                this.S = ug1;
                this.T = str;
                this.n0 = 10;
                n = r42222.n(this);
                if (n == enumC7579tT16) {
                }
                if (((Boolean) n).booleanValue()) {
                }
                break;
            case 10:
                str = this.T;
                ug1 = (UG1) this.S;
                v41 = (V41) this.R;
                interfaceC7329sT2 = (InterfaceC7329sT) this.o0;
                LX2.c(obj);
                n = obj;
                if (((Boolean) n).booleanValue()) {
                }
                break;
            case 11:
                str = this.T;
                ug1 = (UG1) this.S;
                v41 = (V41) this.R;
                interfaceC7329sT2 = (InterfaceC7329sT) this.o0;
                LX2.c(obj);
                MayaForegroundService mayaForegroundService102 = this.p0;
                C0555Fi0 c0555Fi02 = EnumC0392Dt1.O;
                String str1102 = v41.n;
                c0555Fi02.getClass();
                mayaForegroundService102.J2 = C0555Fi0.j(str1102);
                this.p0.M2 = false;
                MayaForegroundService.I6.i(this.p0.J2);
                if (!this.p0.M2) {
                }
                this.p0.O2 = v41.d;
                mayaForegroundService = this.p0;
                if (mayaForegroundService.M2) {
                }
                mayaForegroundService.Q2 = j2;
                MayaForegroundService mayaForegroundService112 = this.p0;
                if (str3 != null) {
                }
                mayaForegroundService112.P2 = str4;
                EnumC0392Dt1 enumC0392Dt132 = this.p0.J2;
                String str1112 = this.p0.P2;
                boolean z162 = this.p0.M2;
                Objects.toString(enumC0392Dt132);
                Context applicationContext32 = this.p0.getApplicationContext();
                Z71 l32 = Z71.r.l(applicationContext32);
                this.p0.V0 = l32;
                this.p0.q1 = TO0.h.l(applicationContext32);
                f2 = AbstractC4088fV2.f(applicationContext32);
                MayaForegroundService mayaForegroundService122 = this.p0;
                mayaForegroundService122.D0 = false;
                mayaForegroundService122.F0 = 0 * 60000;
                if (((C1825Ro) f2.c).a) {
                }
                LL0 ll022 = new LL0(applicationContext32);
                la2 = new LA2(ll022);
                x62 = this.p0.F2;
                if (x62 == null) {
                }
                AtomicReference atomicReference162 = new AtomicReference("");
                str5 = "PRICING plan live=";
                KX2.d(interfaceC7329sT2, null, 0, new C5974n21(atomicReference162, this.p0, ll022, la2, null), 3);
                MayaForegroundService mayaForegroundService132 = this.p0;
                HashMap hashMap2 = YQ1.b;
                mayaForegroundService132.J1 = C5435kt0.n(v41.D, v41.E, v41.F, v41.G);
                C0066Aq.g.v(applicationContext32).c(v41.e());
                C1742Qt0 c1742Qt022 = new C1742Qt0(applicationContext32, IW1.g.d(applicationContext32).d(), v41.a);
                C9114zb2 c9114zb222 = new C9114zb2(new C6819qQ0(applicationContext32, 12), new C6819qQ0(applicationContext32, 13), new C6819qQ0(applicationContext32, 14));
                l32.r(new C6224o21(c9114zb222, null, 0));
                this.p0.R3 = new C6224o21(c9114zb222, null, 1);
                G81.o.m(applicationContext32).n(new LW0(this.p0, 25));
                boolean z172 = v41.v;
                if (!C4536hI0.w.r(this.p0.getApplicationContext()).s()) {
                }
                l32.k = z172;
                l32.l = false;
                if (i2 < 0) {
                }
                l32.o = i2;
                LV a112 = AbstractC7349sY.a();
                C8473x21 c8473x212 = new C8473x21(applicationContext32, null);
                this.o0 = interfaceC7329sT2;
                this.R = v41;
                this.S = ug1;
                this.T = str;
                this.U = str3;
                this.V = applicationContext32;
                this.W = l32;
                this.X = ll022;
                this.Y = la2;
                this.Z = x62;
                this.a0 = atomicReference162;
                this.b0 = c1742Qt022;
                this.c0 = c9114zb222;
                String str1122 = str;
                this.n0 = 12;
                h2 = KX2.h(a112, c8473x212, this);
                enumC7579tT = enumC7579tT16;
                if (h2 != enumC7579tT) {
                }
                break;
            case 12:
                C9114zb2 c9114zb24 = (C9114zb2) this.c0;
                C1742Qt0 c1742Qt03 = (C1742Qt0) this.b0;
                AtomicReference atomicReference19 = (AtomicReference) this.a0;
                X62 x623 = (X62) this.Z;
                LA2 la23 = (LA2) this.Y;
                LL0 ll04 = (LL0) this.X;
                Z71 z7119 = (Z71) this.W;
                Context context20 = (Context) this.V;
                String str141 = (String) this.U;
                str7 = this.T;
                UG1 ug129 = (UG1) this.S;
                V41 v4129 = (V41) this.R;
                InterfaceC7329sT interfaceC7329sT22 = (InterfaceC7329sT) this.o0;
                LX2.c(obj);
                str5 = "PRICING plan live=";
                enumC7579tT = enumC7579tT16;
                ll0 = ll04;
                x622 = x623;
                c1742Qt0 = c1742Qt03;
                c9114zb2 = c9114zb24;
                interfaceC7329sT6 = interfaceC7329sT22;
                str6 = str141;
                la2 = la23;
                atomicReference = atomicReference19;
                z71 = z7119;
                ug13 = ug129;
                context = context20;
                v414 = v4129;
                AbstractC0931Iy0.a(context);
                r = C4536hI0.w.r(context);
                this.o0 = interfaceC7329sT6;
                this.R = v414;
                this.S = ug13;
                this.T = str7;
                this.U = str6;
                this.V = context;
                this.W = z71;
                this.X = ll0;
                this.Y = la2;
                this.Z = x622;
                this.a0 = atomicReference;
                this.b0 = c1742Qt0;
                this.c0 = c9114zb2;
                this.d0 = r;
                InterfaceC7329sT interfaceC7329sT172 = interfaceC7329sT6;
                this.n0 = 13;
                if (r.H(this) == enumC7579tT) {
                }
                interfaceC7329sT6 = interfaceC7329sT172;
                ug14 = ug13;
                str8 = str7;
                z712 = z71;
                atomicReference2 = atomicReference;
                LL0 ll032 = ll0;
                InterfaceC7329sT interfaceC7329sT182 = interfaceC7329sT6;
                str9 = str6;
                c4536hI0 = r;
                LA2 la222 = la2;
                context2 = context;
                C9114zb2 c9114zb232 = c9114zb2;
                v415 = v414;
                KX2.b(interfaceC7329sT182, null, new B21(c4536hI0, null), 3);
                YE ye2 = new YE(c4536hI0, null, 4);
                C2172Uw2 c2172Uw23 = C2172Uw2.a;
                C2172Uw2.y(context2);
                C2172Uw2.E();
                C2172Uw2.W(new C6343oW0(this.p0, 26));
                r72 = this.p0.S1;
                if (r72 != null) {
                }
                EnumC7579tT enumC7579tT172 = enumC7579tT;
                R72 r7222 = new R72(context2, new C6343oW0(this.p0, 27));
                r7222.e();
                C1825Ro c1825Ro2 = (C1825Ro) AbstractC4088fV2.f(context2).c;
                if (c1825Ro2.a) {
                    break;
                }
                r7222.r = c1825Ro2.a || c1825Ro2.d;
                this.p0.S1 = r7222;
                C7939uu1 c7939uu12 = new C7939uu1(context2);
                C5269kD2 c5269kD22 = new C5269kD2(context2, c9114zb232);
                C2076Ty2 c2076Ty22 = new C2076Ty2(context2);
                c5843mW0 = this.p0.m3;
                U5 u518 = new U5(c5843mW0, (byte) 0, (byte) 0);
                C7397sk c7397sk2 = new C7397sk(context2);
                MJ1 mj12 = new MJ1(context2);
                WB wb6 = new WB(context2, c9114zb232);
                YG2 yg22 = new YG2(context2);
                C8841yW c8841yW8 = new C8841yW(context2, 3);
                U5 u522 = new U5(this.p0.H4);
                c5843mW02 = this.p0.I4;
                U5 u532 = new U5(c5843mW02, (byte) 0);
                AX ax2 = new AX(context2, this.p0.E4);
                C4380gg c4380gg2 = new C4380gg(context2);
                C6069nQ0 c6069nQ04 = new C6069nQ0(z712, this.p0.getApplicationContext(), this.p0.R3);
                HD2 hd22 = new HD2(context2);
                U5 u542 = new U5(CM1.e.s(context2));
                C0448Eh1 c0448Eh12 = new C0448Eh1(context2);
                P42 p4211 = new P42(context2, 4);
                MayaForegroundService mayaForegroundService142 = this.p0;
                C6544pK c6544pK2 = new C6544pK(context2, mayaForegroundService142.R4, z712, mayaForegroundService142.L4);
                U5 u552 = new U5(context2);
                ww0 = this.p0.L3;
                U5 u562 = new U5(ww0, (short) 0);
                GF gf2 = new GF(context2);
                C3251cA1 c3251cA12 = new C3251cA1(context2);
                P42 p4222 = new P42(context2, 0);
                MO0 mo02 = new MO0(context2);
                KB kb2 = new KB(context2);
                C8103vZ c8103vZ2 = new C8103vZ(context2, v415.a);
                C8841yW c8841yW22 = new C8841yW(context2, 2);
                P42 p4232 = new P42(context2, 5);
                C8841yW c8841yW32 = new C8841yW(context2, 5);
                P42 p4242 = new P42(context2, 1);
                DO1 do13 = new DO1(context2);
                WB wb22 = new WB(v415.f(), v415.l);
                UQ0 uq02 = new UQ0();
                WB wb32 = new WB(context2, new LW0(this.p0, 26));
                ww02 = this.p0.U4;
                U5 u572 = new U5(ww02, 0);
                C8453wy c8453wy2 = new C8453wy(this.p0.k4);
                U5 u582 = new U5(this.p0.F4);
                U5 u592 = new U5(this.p0.n4, (short) 0);
                WB wb42 = new WB(context2, this.p0.E4);
                C2676Zs2 c2676Zs22 = new C2676Zs2(context2);
                P42 p4252 = new P42(context2, 10);
                yq1 = this.p0.J1;
                JB2 jb22 = new JB2(context2, yq1);
                C3256cB2 c3256cB22 = new C3256cB2(context2);
                W52 w522 = new W52(context2);
                C1438Nv0 c1438Nv02 = new C1438Nv0(context2, c1742Qt0);
                yq12 = this.p0.J1;
                C8841yW c8841yW42 = new C8841yW(c9114zb232, yq12);
                c5843mW03 = this.p0.G3;
                U5 u5102 = new U5(c5843mW03, (byte) 0, false);
                c5843mW04 = this.p0.N4;
                U5 u5112 = new U5(c5843mW04, 0);
                ww03 = this.p0.T4;
                U5 u5122 = new U5(ww03, (char) 0);
                C8841yW c8841yW52 = new C8841yW(v415.a(), v415.c());
                C5494l71 c5494l712 = new C5494l71(context2);
                C5372kd1 c5372kd12 = new C5372kd1(context2);
                P42 p4262 = new P42(context2, 8);
                P42 p4272 = new P42(context2, 9);
                C6069nQ0 c6069nQ022 = new C6069nQ0(context2, ll032, v415.b());
                c5843mW05 = this.p0.M3;
                M02 m022 = new M02(c5843mW05);
                U5 u5132 = new U5((C4506hA2) this.p0.X4.getValue());
                c5843mW06 = this.p0.Q3;
                U5 u5142 = new U5(c5843mW06, (char) 0);
                U5 u5152 = new U5(this.p0.z3, (byte) 0);
                C0285Cs2 c0285Cs22 = new C0285Cs2(context2);
                C3725e32 c3725e322 = new C3725e32(context2);
                WO0 wo02 = new WO0(this.p0.J4);
                E02 e022 = new E02(context2, new C3362cc0(this.p0, null, 3));
                c5843mW07 = this.p0.K4;
                U5 u5162 = new U5(c5843mW07);
                U5 u5172 = new U5(this.p0.L4);
                ww04 = this.p0.b5;
                DO1 do122 = new DO1(ww04);
                C3236c62 c3236c623 = new C3236c62(context2, 1);
                C0733Ha2 c0733Ha22 = new C0733Ha2(context2, c1742Qt0);
                C3236c62 c3236c6222 = new C3236c62(context2, 0);
                C6077nS0 c6077nS02 = new C6077nS0(this.p0.V4, context2);
                C6069nQ0 c6069nQ032 = new C6069nQ0(this.p0.V4, context2);
                BG0 bg02 = new BG0(this.p0.V4, context2);
                C6649pk0 c6649pk02 = new C6649pk0(this.p0.V4, context2);
                PI1 pi12 = new PI1(context2);
                C8841yW c8841yW62 = new C8841yW(context2, x622);
                P42 p4282 = new P42(context2, 3);
                C8841yW c8841yW72 = new C8841yW(context2, new LW0(this.p0, 27));
                P42 p4292 = new P42(context2, 7);
                P42 p42102 = new P42(context2, 6);
                C51 c512 = new C51(context2, new LW0(this.p0, 28));
                C4907im1 c4907im12 = new C4907im1(context2);
                WB wb52 = new WB(context2, new LW0(this.p0, 29), new G21(this.p0, 0));
                c5843mW08 = this.p0.r3;
                c0157Bm2 = new C0157Bm2(TK.m(c7939uu12, c5269kD22, c2076Ty22, u518, c7397sk2, mj12, wb6, yg22, c8841yW8, u522, u532, ax2, c4380gg2, c6069nQ04, hd22, u542, c0448Eh12, p4211, c6544pK2, u552, u562, gf2, c3251cA12, p4222, mo02, kb2, c8103vZ2, c8841yW22, p4232, c8841yW32, p4242, do13, wb22, uq02, wb32, u572, c8453wy2, u582, u592, wb42, c2676Zs22, p4252, ll032, la222, jb22, c3256cB22, w522, c1438Nv02, c8841yW42, u5102, u5112, u5122, c8841yW52, c5494l712, c5372kd12, p4262, p4272, c6069nQ022, m022, u5132, u5142, u5152, c0285Cs22, c3725e322, wo02, e022, u5162, u5172, do122, c3236c623, c0733Ha22, c3236c6222, c6077nS02, c6069nQ032, bg02, c6649pk02, pi12, c8841yW62, p4282, c8841yW72, p4292, p42102, c512, c4907im12, wb52, new C7452sx2(c5843mW08, context2), new C0145Bj2(context2), new P42(context2, 2), new C1282Mi0(context2), new C0451Ei0(context2, c9114zb232), new C0035Ai0(context2), new C6145nj0(context2, c9114zb232), new C0760Hh1(context2), new C0029Ag2(context2), new C6469p10(context2), new C5909mm2(context2), new C6895qj0(context2), new TI0(context2)), ye2, new WB0(c4536hI0, null, 1), new WB0(context2, null, 2), new C6819qQ0(context2, 15), new Q7(context2, 9), new Q7(context2, 10));
                i21 = this;
                i21.p0.r1 = c0157Bm2;
                C3534dI1.X.v(i21.p0.getApplicationContext()).y = c0157Bm2;
                File file52 = W5.a;
                W5.b(i21.p0.getApplicationContext());
                String k4 = B02.g.i(i21.p0.getApplicationContext()).k();
                s5 = i21.p0.C1;
                if (s5 != null) {
                }
                c9109za1 = i21.p0.D1;
                if (c9109za1 != null) {
                    break;
                }
                s52 = i21.p0.C1;
                if (s52 != null) {
                }
                c9109za12 = i21.p0.D1;
                if (c9109za12 != null) {
                }
                c4796iK12 = i21.p0.E1;
                if (c4796iK12 != null) {
                }
                op12 = i21.p0.F1;
                if (op12 != null) {
                }
                dh3 = i21.p0.I1;
                if (dh3 != null) {
                }
                c5166jo22 = i21.p0.H1;
                if (c5166jo22 != null) {
                }
                c6323oR02 = i21.p0.M1;
                if (c6323oR02 != null) {
                }
                mayaForegroundService2 = i21.p0;
                M92 m9222 = MayaForegroundService.p6;
                T5 t52 = (T5) m9222.getValue();
                if (t52 != null) {
                }
                if (str23 == null) {
                }
                if (!MayaForegroundService.a0(mayaForegroundService2, str23)) {
                }
                i21.p0.Q1 = c9114zb232;
                MayaForegroundService mayaForegroundService152 = i21.p0;
                as2 = i21.p0.N;
                MayaForegroundService mayaForegroundService162 = i21.p0;
                ug15 = ug14;
                c4536hI02 = c4536hI0;
                str10 = str8;
                v416 = v415;
                str11 = str9;
                mayaForegroundService152.C1 = new S5(as2, c0157Bm2, c9114zb232, new LW0(mayaForegroundService162, 21), k4, new C6343oW0(mayaForegroundService162, 16), new KW0(mayaForegroundService162, 2));
                MayaForegroundService mayaForegroundService172 = i21.p0;
                as3 = i21.p0.N;
                C0628Ga1 m2 = C0628Ga1.i.m(i21.p0.getApplicationContext());
                MayaForegroundService mayaForegroundService182 = i21.p0;
                z713 = z712;
                mayaForegroundService172.D1 = new C9109za1(as3, c0157Bm2, c9114zb232, m2, new LW0(mayaForegroundService182, 22), k4, DC1.f.o(mayaForegroundService182.getApplicationContext()), new C6343oW0(i21.p0, 17));
                MayaForegroundService mayaForegroundService192 = i21.p0;
                as4 = mayaForegroundService192.N;
                yq13 = i21.p0.J1;
                C0628Ga1 p2 = C0628Ga1.k.p(i21.p0.getApplicationContext());
                C2969b21 c2969b212 = new C2969b21(c0157Bm2, null);
                MayaForegroundService mayaForegroundService202 = i21.p0;
                mayaForegroundService192.E1 = new C4796iK1(as4, c9114zb232, yq13, p2, c2969b212, new C6343oW0(mayaForegroundService202, 18), new I11(mayaForegroundService202, 1));
                MayaForegroundService mayaForegroundService212 = i21.p0;
                as5 = mayaForegroundService212.N;
                yq14 = i21.p0.J1;
                C3219c21 c3219c212 = new C3219c21(c0157Bm2, null);
                MayaForegroundService mayaForegroundService222 = i21.p0;
                atomicReference3 = atomicReference2;
                mayaForegroundService212.F1 = new OP1(as5, c9114zb232, yq14, c3219c212, new LW0(mayaForegroundService222, 23), new C3362cc0(mayaForegroundService222, null, 2), new C6343oW0(i21.p0, 19), new C6343oW0(i21.p0, 20), new I11(i21.p0, 2));
                MayaForegroundService mayaForegroundService232 = i21.p0;
                Context applicationContext42 = mayaForegroundService232.getApplicationContext();
                as6 = i21.p0.N;
                JK jk2 = new JK(i21.p0.getApplicationContext());
                yq15 = i21.p0.J1;
                C3470d21 c3470d212 = new C3470d21(c0157Bm2, null);
                C3720e21 c3720e212 = new C3720e21(c0157Bm2, null);
                I11 i112 = new I11(i21.p0, 3);
                Context applicationContext52 = applicationContext42.getApplicationContext();
                mayaForegroundService232.I1 = new DH(as6, c9114zb232, jk2, yq15, c3470d212, c3720e212, new E0(applicationContext52, 12), C6536pI.b.w(applicationContext52), i112);
                MayaForegroundService mayaForegroundService242 = i21.p0;
                as7 = i21.p0.N;
                yq16 = i21.p0.J1;
                mayaForegroundService242.H1 = new C5166jo2(as7, c9114zb232, yq16, C2344Wn2.i.o(i21.p0.getApplicationContext()), IQ0.k.j(i21.p0.getApplicationContext()), new C4222g21(c0157Bm2, null), new C6343oW0(i21.p0, 21), new I11(i21.p0, 4));
                MayaForegroundService mayaForegroundService252 = i21.p0;
                as8 = i21.p0.N;
                C1221Lt C2 = C1221Lt.i.C(i21.p0.getApplicationContext());
                C3572dS s22 = C3572dS.h.s(i21.p0.getApplicationContext());
                C7822uR0 k22 = C7822uR0.i.k(i21.p0.getApplicationContext());
                yq17 = i21.p0.J1;
                c0157Bm22 = c0157Bm2;
                context3 = context2;
                mayaForegroundService252.M1 = new C6323oR0(as8, c9114zb232, C2, s22, k22, yq17, C5671lp2.g.y(i21.p0.getApplicationContext()), new C4724i21(i21.p0, null), new C6343oW0(i21.p0, 22), new C6343oW0(i21.p0, 23));
                if (i21.p0.t1) {
                }
                str12 = n2;
                if (!i21.q0) {
                }
                l2 = (i21.q0 || i21.r0) ? "" : MayaForegroundService.l(i21.p0, v416.h);
                if (!i21.q0) {
                }
                if (!i21.q0) {
                }
                s = c4536hI02.s();
                if (i21.r0) {
                }
                str14 = str13;
                if (!i21.r0) {
                }
                break;
            case TYPE_UINT32_VALUE:
                r = (C4536hI0) this.d0;
                c9114zb2 = (C9114zb2) this.c0;
                c1742Qt0 = (C1742Qt0) this.b0;
                atomicReference = (AtomicReference) this.a0;
                x622 = (X62) this.Z;
                la2 = (LA2) this.Y;
                LL0 ll05 = (LL0) this.X;
                z71 = (Z71) this.W;
                context = (Context) this.V;
                str6 = (String) this.U;
                String str142 = this.T;
                ug13 = (UG1) this.S;
                v414 = (V41) this.R;
                interfaceC7329sT6 = (InterfaceC7329sT) this.o0;
                try {
                    LX2.c(obj);
                } catch (Throwable unused4) {
                }
                str5 = "PRICING plan live=";
                enumC7579tT = enumC7579tT16;
                ll0 = ll05;
                str7 = str142;
                ug14 = ug13;
                str8 = str7;
                z712 = z71;
                atomicReference2 = atomicReference;
                LL0 ll0322 = ll0;
                InterfaceC7329sT interfaceC7329sT1822 = interfaceC7329sT6;
                str9 = str6;
                c4536hI0 = r;
                LA2 la2222 = la2;
                context2 = context;
                C9114zb2 c9114zb2322 = c9114zb2;
                v415 = v414;
                KX2.b(interfaceC7329sT1822, null, new B21(c4536hI0, null), 3);
                YE ye22 = new YE(c4536hI0, null, 4);
                C2172Uw2 c2172Uw232 = C2172Uw2.a;
                C2172Uw2.y(context2);
                C2172Uw2.E();
                C2172Uw2.W(new C6343oW0(this.p0, 26));
                r72 = this.p0.S1;
                if (r72 != null) {
                }
                EnumC7579tT enumC7579tT1722 = enumC7579tT;
                R72 r72222 = new R72(context2, new C6343oW0(this.p0, 27));
                r72222.e();
                C1825Ro c1825Ro22 = (C1825Ro) AbstractC4088fV2.f(context2).c;
                r72222.r = c1825Ro22.a || c1825Ro22.d;
                this.p0.S1 = r72222;
                C7939uu1 c7939uu122 = new C7939uu1(context2);
                C5269kD2 c5269kD222 = new C5269kD2(context2, c9114zb2322);
                C2076Ty2 c2076Ty222 = new C2076Ty2(context2);
                c5843mW0 = this.p0.m3;
                U5 u5182 = new U5(c5843mW0, (byte) 0, (byte) 0);
                C7397sk c7397sk22 = new C7397sk(context2);
                MJ1 mj122 = new MJ1(context2);
                WB wb62 = new WB(context2, c9114zb2322);
                YG2 yg222 = new YG2(context2);
                C8841yW c8841yW82 = new C8841yW(context2, 3);
                U5 u5222 = new U5(this.p0.H4);
                c5843mW02 = this.p0.I4;
                U5 u5322 = new U5(c5843mW02, (byte) 0);
                AX ax22 = new AX(context2, this.p0.E4);
                C4380gg c4380gg22 = new C4380gg(context2);
                C6069nQ0 c6069nQ042 = new C6069nQ0(z712, this.p0.getApplicationContext(), this.p0.R3);
                HD2 hd222 = new HD2(context2);
                U5 u5422 = new U5(CM1.e.s(context2));
                C0448Eh1 c0448Eh122 = new C0448Eh1(context2);
                P42 p42112 = new P42(context2, 4);
                MayaForegroundService mayaForegroundService1422 = this.p0;
                C6544pK c6544pK22 = new C6544pK(context2, mayaForegroundService1422.R4, z712, mayaForegroundService1422.L4);
                U5 u5522 = new U5(context2);
                ww0 = this.p0.L3;
                U5 u5622 = new U5(ww0, (short) 0);
                GF gf22 = new GF(context2);
                C3251cA1 c3251cA122 = new C3251cA1(context2);
                P42 p42222 = new P42(context2, 0);
                MO0 mo022 = new MO0(context2);
                KB kb22 = new KB(context2);
                C8103vZ c8103vZ22 = new C8103vZ(context2, v415.a);
                C8841yW c8841yW222 = new C8841yW(context2, 2);
                P42 p42322 = new P42(context2, 5);
                C8841yW c8841yW322 = new C8841yW(context2, 5);
                P42 p42422 = new P42(context2, 1);
                DO1 do132 = new DO1(context2);
                WB wb222 = new WB(v415.f(), v415.l);
                UQ0 uq022 = new UQ0();
                WB wb322 = new WB(context2, new LW0(this.p0, 26));
                ww02 = this.p0.U4;
                U5 u5722 = new U5(ww02, 0);
                C8453wy c8453wy22 = new C8453wy(this.p0.k4);
                U5 u5822 = new U5(this.p0.F4);
                U5 u5922 = new U5(this.p0.n4, (short) 0);
                WB wb422 = new WB(context2, this.p0.E4);
                C2676Zs2 c2676Zs222 = new C2676Zs2(context2);
                P42 p42522 = new P42(context2, 10);
                yq1 = this.p0.J1;
                JB2 jb222 = new JB2(context2, yq1);
                C3256cB2 c3256cB222 = new C3256cB2(context2);
                W52 w5222 = new W52(context2);
                C1438Nv0 c1438Nv022 = new C1438Nv0(context2, c1742Qt0);
                yq12 = this.p0.J1;
                C8841yW c8841yW422 = new C8841yW(c9114zb2322, yq12);
                c5843mW03 = this.p0.G3;
                U5 u51022 = new U5(c5843mW03, (byte) 0, false);
                c5843mW04 = this.p0.N4;
                U5 u51122 = new U5(c5843mW04, 0);
                ww03 = this.p0.T4;
                U5 u51222 = new U5(ww03, (char) 0);
                C8841yW c8841yW522 = new C8841yW(v415.a(), v415.c());
                C5494l71 c5494l7122 = new C5494l71(context2);
                C5372kd1 c5372kd122 = new C5372kd1(context2);
                P42 p42622 = new P42(context2, 8);
                P42 p42722 = new P42(context2, 9);
                C6069nQ0 c6069nQ0222 = new C6069nQ0(context2, ll0322, v415.b());
                c5843mW05 = this.p0.M3;
                M02 m0222 = new M02(c5843mW05);
                U5 u51322 = new U5((C4506hA2) this.p0.X4.getValue());
                c5843mW06 = this.p0.Q3;
                U5 u51422 = new U5(c5843mW06, (char) 0);
                U5 u51522 = new U5(this.p0.z3, (byte) 0);
                C0285Cs2 c0285Cs222 = new C0285Cs2(context2);
                C3725e32 c3725e3222 = new C3725e32(context2);
                WO0 wo022 = new WO0(this.p0.J4);
                E02 e0222 = new E02(context2, new C3362cc0(this.p0, null, 3));
                c5843mW07 = this.p0.K4;
                U5 u51622 = new U5(c5843mW07);
                U5 u51722 = new U5(this.p0.L4);
                ww04 = this.p0.b5;
                DO1 do1222 = new DO1(ww04);
                C3236c62 c3236c6232 = new C3236c62(context2, 1);
                C0733Ha2 c0733Ha222 = new C0733Ha2(context2, c1742Qt0);
                C3236c62 c3236c62222 = new C3236c62(context2, 0);
                C6077nS0 c6077nS022 = new C6077nS0(this.p0.V4, context2);
                C6069nQ0 c6069nQ0322 = new C6069nQ0(this.p0.V4, context2);
                BG0 bg022 = new BG0(this.p0.V4, context2);
                C6649pk0 c6649pk022 = new C6649pk0(this.p0.V4, context2);
                PI1 pi122 = new PI1(context2);
                C8841yW c8841yW622 = new C8841yW(context2, x622);
                P42 p42822 = new P42(context2, 3);
                C8841yW c8841yW722 = new C8841yW(context2, new LW0(this.p0, 27));
                P42 p42922 = new P42(context2, 7);
                P42 p421022 = new P42(context2, 6);
                C51 c5122 = new C51(context2, new LW0(this.p0, 28));
                C4907im1 c4907im122 = new C4907im1(context2);
                WB wb522 = new WB(context2, new LW0(this.p0, 29), new G21(this.p0, 0));
                c5843mW08 = this.p0.r3;
                c0157Bm2 = new C0157Bm2(TK.m(c7939uu122, c5269kD222, c2076Ty222, u5182, c7397sk22, mj122, wb62, yg222, c8841yW82, u5222, u5322, ax22, c4380gg22, c6069nQ042, hd222, u5422, c0448Eh122, p42112, c6544pK22, u5522, u5622, gf22, c3251cA122, p42222, mo022, kb22, c8103vZ22, c8841yW222, p42322, c8841yW322, p42422, do132, wb222, uq022, wb322, u5722, c8453wy22, u5822, u5922, wb422, c2676Zs222, p42522, ll0322, la2222, jb222, c3256cB222, w5222, c1438Nv022, c8841yW422, u51022, u51122, u51222, c8841yW522, c5494l7122, c5372kd122, p42622, p42722, c6069nQ0222, m0222, u51322, u51422, u51522, c0285Cs222, c3725e3222, wo022, e0222, u51622, u51722, do1222, c3236c6232, c0733Ha222, c3236c62222, c6077nS022, c6069nQ0322, bg022, c6649pk022, pi122, c8841yW622, p42822, c8841yW722, p42922, p421022, c5122, c4907im122, wb522, new C7452sx2(c5843mW08, context2), new C0145Bj2(context2), new P42(context2, 2), new C1282Mi0(context2), new C0451Ei0(context2, c9114zb2322), new C0035Ai0(context2), new C6145nj0(context2, c9114zb2322), new C0760Hh1(context2), new C0029Ag2(context2), new C6469p10(context2), new C5909mm2(context2), new C6895qj0(context2), new TI0(context2)), ye22, new WB0(c4536hI0, null, 1), new WB0(context2, null, 2), new C6819qQ0(context2, 15), new Q7(context2, 9), new Q7(context2, 10));
                i21 = this;
                i21.p0.r1 = c0157Bm2;
                C3534dI1.X.v(i21.p0.getApplicationContext()).y = c0157Bm2;
                File file522 = W5.a;
                W5.b(i21.p0.getApplicationContext());
                String k42 = B02.g.i(i21.p0.getApplicationContext()).k();
                s5 = i21.p0.C1;
                if (s5 != null) {
                }
                c9109za1 = i21.p0.D1;
                if (c9109za1 != null) {
                }
                s52 = i21.p0.C1;
                if (s52 != null) {
                }
                c9109za12 = i21.p0.D1;
                if (c9109za12 != null) {
                }
                c4796iK12 = i21.p0.E1;
                if (c4796iK12 != null) {
                }
                op12 = i21.p0.F1;
                if (op12 != null) {
                }
                dh3 = i21.p0.I1;
                if (dh3 != null) {
                }
                c5166jo22 = i21.p0.H1;
                if (c5166jo22 != null) {
                }
                c6323oR02 = i21.p0.M1;
                if (c6323oR02 != null) {
                }
                mayaForegroundService2 = i21.p0;
                M92 m92222 = MayaForegroundService.p6;
                T5 t522 = (T5) m92222.getValue();
                if (t522 != null) {
                }
                if (str23 == null) {
                }
                if (!MayaForegroundService.a0(mayaForegroundService2, str23)) {
                }
                i21.p0.Q1 = c9114zb2322;
                MayaForegroundService mayaForegroundService1522 = i21.p0;
                as2 = i21.p0.N;
                MayaForegroundService mayaForegroundService1622 = i21.p0;
                ug15 = ug14;
                c4536hI02 = c4536hI0;
                str10 = str8;
                v416 = v415;
                str11 = str9;
                mayaForegroundService1522.C1 = new S5(as2, c0157Bm2, c9114zb2322, new LW0(mayaForegroundService1622, 21), k42, new C6343oW0(mayaForegroundService1622, 16), new KW0(mayaForegroundService1622, 2));
                MayaForegroundService mayaForegroundService1722 = i21.p0;
                as3 = i21.p0.N;
                C0628Ga1 m22 = C0628Ga1.i.m(i21.p0.getApplicationContext());
                MayaForegroundService mayaForegroundService1822 = i21.p0;
                z713 = z712;
                mayaForegroundService1722.D1 = new C9109za1(as3, c0157Bm2, c9114zb2322, m22, new LW0(mayaForegroundService1822, 22), k42, DC1.f.o(mayaForegroundService1822.getApplicationContext()), new C6343oW0(i21.p0, 17));
                MayaForegroundService mayaForegroundService1922 = i21.p0;
                as4 = mayaForegroundService1922.N;
                yq13 = i21.p0.J1;
                C0628Ga1 p22 = C0628Ga1.k.p(i21.p0.getApplicationContext());
                C2969b21 c2969b2122 = new C2969b21(c0157Bm2, null);
                MayaForegroundService mayaForegroundService2022 = i21.p0;
                mayaForegroundService1922.E1 = new C4796iK1(as4, c9114zb2322, yq13, p22, c2969b2122, new C6343oW0(mayaForegroundService2022, 18), new I11(mayaForegroundService2022, 1));
                MayaForegroundService mayaForegroundService2122 = i21.p0;
                as5 = mayaForegroundService2122.N;
                yq14 = i21.p0.J1;
                C3219c21 c3219c2122 = new C3219c21(c0157Bm2, null);
                MayaForegroundService mayaForegroundService2222 = i21.p0;
                atomicReference3 = atomicReference2;
                mayaForegroundService2122.F1 = new OP1(as5, c9114zb2322, yq14, c3219c2122, new LW0(mayaForegroundService2222, 23), new C3362cc0(mayaForegroundService2222, null, 2), new C6343oW0(i21.p0, 19), new C6343oW0(i21.p0, 20), new I11(i21.p0, 2));
                MayaForegroundService mayaForegroundService2322 = i21.p0;
                Context applicationContext422 = mayaForegroundService2322.getApplicationContext();
                as6 = i21.p0.N;
                JK jk22 = new JK(i21.p0.getApplicationContext());
                yq15 = i21.p0.J1;
                C3470d21 c3470d2122 = new C3470d21(c0157Bm2, null);
                C3720e21 c3720e2122 = new C3720e21(c0157Bm2, null);
                I11 i1122 = new I11(i21.p0, 3);
                Context applicationContext522 = applicationContext422.getApplicationContext();
                mayaForegroundService2322.I1 = new DH(as6, c9114zb2322, jk22, yq15, c3470d2122, c3720e2122, new E0(applicationContext522, 12), C6536pI.b.w(applicationContext522), i1122);
                MayaForegroundService mayaForegroundService2422 = i21.p0;
                as7 = i21.p0.N;
                yq16 = i21.p0.J1;
                mayaForegroundService2422.H1 = new C5166jo2(as7, c9114zb2322, yq16, C2344Wn2.i.o(i21.p0.getApplicationContext()), IQ0.k.j(i21.p0.getApplicationContext()), new C4222g21(c0157Bm2, null), new C6343oW0(i21.p0, 21), new I11(i21.p0, 4));
                MayaForegroundService mayaForegroundService2522 = i21.p0;
                as8 = i21.p0.N;
                C1221Lt C22 = C1221Lt.i.C(i21.p0.getApplicationContext());
                C3572dS s222 = C3572dS.h.s(i21.p0.getApplicationContext());
                C7822uR0 k222 = C7822uR0.i.k(i21.p0.getApplicationContext());
                yq17 = i21.p0.J1;
                c0157Bm22 = c0157Bm2;
                context3 = context2;
                mayaForegroundService2522.M1 = new C6323oR0(as8, c9114zb2322, C22, s222, k222, yq17, C5671lp2.g.y(i21.p0.getApplicationContext()), new C4724i21(i21.p0, null), new C6343oW0(i21.p0, 22), new C6343oW0(i21.p0, 23));
                if (i21.p0.t1) {
                }
                str12 = n2;
                if (!i21.q0) {
                }
                l2 = (i21.q0 || i21.r0) ? "" : MayaForegroundService.l(i21.p0, v416.h);
                if (!i21.q0) {
                }
                if (!i21.q0) {
                }
                s = c4536hI02.s();
                if (i21.r0) {
                }
                str14 = str13;
                if (!i21.r0) {
                }
                break;
            case TYPE_ENUM_VALUE:
                boolean z24 = this.m0;
                str14 = (String) this.c0;
                l2 = (String) this.b0;
                str12 = (String) this.a0;
                c0157Bm23 = (C0157Bm2) this.Z;
                C4536hI0 c4536hI014 = (C4536hI0) this.Y;
                atomicReference4 = (AtomicReference) this.X;
                z714 = (Z71) this.W;
                context4 = (Context) this.V;
                str15 = (String) this.U;
                str16 = this.T;
                UG1 ug130 = (UG1) this.S;
                V41 v4130 = (V41) this.R;
                InterfaceC7329sT interfaceC7329sT23 = (InterfaceC7329sT) this.o0;
                LX2.c(obj);
                str5 = "PRICING plan live=";
                i21 = this;
                enumC7579tT2 = enumC7579tT16;
                s = z24;
                v417 = v4130;
                ug16 = ug130;
                c4536hI03 = c4536hI014;
                interfaceC7329sT7 = interfaceC7329sT23;
                h3 = obj;
                str34 = (String) h3;
                if (str34 == null) {
                    break;
                }
                enumC7579tT3 = enumC7579tT2;
                interfaceC7329sT8 = interfaceC7329sT7;
                str18 = str12;
                str21 = str14;
                str22 = null;
                V41 v41252 = v417;
                z2 = s;
                ug17 = ug16;
                str19 = str16;
                context5 = context4;
                atomicReference5 = atomicReference4;
                c0157Bm24 = c0157Bm23;
                str17 = l2;
                v418 = v41252;
                String str1392 = str15;
                z715 = z714;
                c4536hI04 = c4536hI03;
                str20 = str1392;
                as9 = i21.p0.N;
                str24 = str22;
                str25 = str21;
                str26 = str17;
                str27 = str18;
                KX2.d(as9, AbstractC7349sY.a(), 0, new C5474l21(context5, null), 2);
                LV a1222 = AbstractC7349sY.a();
                C8723y21 c8723y2122 = new C8723y21(context5, v418, null);
                i21.o0 = interfaceC7329sT8;
                i21.R = v418;
                i21.S = ug17;
                i21.T = str19;
                i21.U = str20;
                i21.V = context5;
                i21.W = z715;
                i21.X = atomicReference5;
                i21.Y = c4536hI04;
                i21.Z = c0157Bm24;
                str30 = str27;
                i21.a0 = str30;
                str29 = str26;
                i21.b0 = str29;
                str28 = str25;
                i21.c0 = str28;
                interfaceC7329sT9 = interfaceC7329sT8;
                i21.d0 = str24;
                str24 = str24;
                z3 = z2;
                i21.m0 = z3;
                z2 = z3;
                i21.n0 = 15;
                h4 = KX2.h(a1222, c8723y2122, i21);
                enumC7579tT4 = enumC7579tT3;
                if (h4 == enumC7579tT4) {
                }
                break;
            case 15:
                boolean z25 = this.m0;
                str31 = (String) this.d0;
                str33 = (String) this.c0;
                str29 = (String) this.b0;
                str32 = (String) this.a0;
                c0157Bm24 = (C0157Bm2) this.Z;
                c4536hI04 = (C4536hI0) this.Y;
                atomicReference5 = (AtomicReference) this.X;
                z715 = (Z71) this.W;
                context5 = (Context) this.V;
                str20 = (String) this.U;
                str19 = this.T;
                UG1 ug131 = (UG1) this.S;
                v419 = (V41) this.R;
                interfaceC7329sT9 = (InterfaceC7329sT) this.o0;
                try {
                    LX2.c(obj);
                    h4 = obj;
                    str5 = "PRICING plan live=";
                    i21 = this;
                    enumC7579tT4 = enumC7579tT16;
                    ug17 = ug131;
                    z2 = z25;
                    a2 = (String) h4;
                } catch (Throwable th54) {
                    th = th54;
                    str5 = "PRICING plan live=";
                    i21 = this;
                    enumC7579tT4 = enumC7579tT16;
                    ug17 = ug131;
                    z2 = z25;
                    a2 = LX2.a(th);
                    ug18 = ug17;
                    enumC7579tT5 = enumC7579tT4;
                    v4110 = v419;
                    interfaceC7329sT10 = interfaceC7329sT9;
                    String str117222222 = str33;
                    String str118222222 = str31;
                    str35 = str20;
                    context6 = context5;
                    z716 = z715;
                    atomicReference6 = atomicReference5;
                    c4536hI05 = c4536hI04;
                    c0157Bm25 = c0157Bm24;
                    str36 = str32;
                    str37 = str29;
                    str38 = str117222222;
                    if (SK1.b(a2)) {
                    }
                    str39 = str118222222;
                    String str119222222 = (String) a2;
                    MayaForegroundService mayaForegroundService29222222 = i21.p0;
                    str40 = str119222222;
                    LV a13222222 = AbstractC7349sY.a();
                    C5724m21 c5724m21222222 = new C5724m21(mayaForegroundService29222222, c4536hI05, v4110, null);
                    i21.o0 = interfaceC7329sT10;
                    i21.R = v4110;
                    i21.S = ug18;
                    i21.T = str19;
                    i21.U = str35;
                    i21.V = context6;
                    i21.W = z716;
                    i21.X = atomicReference6;
                    i21.Y = c4536hI05;
                    i21.Z = c0157Bm25;
                    i21.a0 = str36;
                    i21.b0 = str37;
                    str38 = str38;
                    i21.c0 = str38;
                    ug19 = ug18;
                    i21.d0 = str39;
                    str39 = str39;
                    i21.e0 = str40;
                    str40 = str40;
                    z4 = z2;
                    i21.m0 = z4;
                    z2 = z4;
                    i21.n0 = 16;
                    h5 = KX2.h(a13222222, c5724m21222222, i21);
                    enumC7579tT6 = enumC7579tT5;
                    if (h5 != enumC7579tT6) {
                    }
                }
                ug18 = ug17;
                enumC7579tT5 = enumC7579tT4;
                v4110 = v419;
                interfaceC7329sT10 = interfaceC7329sT9;
                String str1172222222 = str33;
                String str1182222222 = str31;
                str35 = str20;
                context6 = context5;
                z716 = z715;
                atomicReference6 = atomicReference5;
                c4536hI05 = c4536hI04;
                c0157Bm25 = c0157Bm24;
                str36 = str32;
                str37 = str29;
                str38 = str1172222222;
                if (SK1.b(a2)) {
                }
                str39 = str1182222222;
                String str1192222222 = (String) a2;
                MayaForegroundService mayaForegroundService292222222 = i21.p0;
                str40 = str1192222222;
                LV a132222222 = AbstractC7349sY.a();
                C5724m21 c5724m212222222 = new C5724m21(mayaForegroundService292222222, c4536hI05, v4110, null);
                i21.o0 = interfaceC7329sT10;
                i21.R = v4110;
                i21.S = ug18;
                i21.T = str19;
                i21.U = str35;
                i21.V = context6;
                i21.W = z716;
                i21.X = atomicReference6;
                i21.Y = c4536hI05;
                i21.Z = c0157Bm25;
                i21.a0 = str36;
                i21.b0 = str37;
                str38 = str38;
                i21.c0 = str38;
                ug19 = ug18;
                i21.d0 = str39;
                str39 = str39;
                i21.e0 = str40;
                str40 = str40;
                z4 = z2;
                i21.m0 = z4;
                z2 = z4;
                i21.n0 = 16;
                h5 = KX2.h(a132222222, c5724m212222222, i21);
                enumC7579tT6 = enumC7579tT5;
                if (h5 != enumC7579tT6) {
                }
                break;
            case 16:
                boolean z26 = this.m0;
                str44 = this.e0;
                str41 = (String) this.d0;
                str38 = (String) this.c0;
                str37 = (String) this.b0;
                str36 = (String) this.a0;
                c0157Bm25 = (C0157Bm2) this.Z;
                c4536hI05 = (C4536hI0) this.Y;
                atomicReference6 = (AtomicReference) this.X;
                z716 = (Z71) this.W;
                context6 = (Context) this.V;
                str43 = (String) this.U;
                z5 = z26;
                str42 = this.T;
                ug110 = (UG1) this.S;
                v4111 = (V41) this.R;
                interfaceC7329sT11 = (InterfaceC7329sT) this.o0;
                try {
                    LX2.c(obj);
                    h5 = obj;
                    str5 = "PRICING plan live=";
                    i21 = this;
                    enumC7579tT6 = enumC7579tT16;
                    a3 = (C1727Qp1) h5;
                    enumC7579tT7 = enumC7579tT6;
                    str45 = str43;
                    ug111 = ug110;
                } catch (Throwable th55) {
                    th = th55;
                    str5 = "PRICING plan live=";
                    ug19 = ug110;
                    i21 = this;
                    enumC7579tT6 = enumC7579tT16;
                    z2 = z5;
                    a3 = LX2.a(th);
                    enumC7579tT7 = enumC7579tT6;
                    str45 = str43;
                    z5 = z2;
                    ug111 = ug19;
                    str46 = str44;
                    c0157Bm26 = c0157Bm25;
                    c4536hI06 = c4536hI05;
                    v4112 = v4111;
                    str47 = str41;
                    interfaceC7329sT12 = interfaceC7329sT11;
                    atomicReference7 = atomicReference6;
                    str48 = str38;
                    z717 = z716;
                    str49 = str37;
                    context7 = context6;
                    str50 = str36;
                    C1727Qp1 i42222 = AbstractC4068fQ2.i("", M30.N);
                    if (SK1.b(a3)) {
                    }
                    C1727Qp1 c1727Qp132222 = (C1727Qp1) a3;
                    str51 = (String) c1727Qp132222.a();
                    set = (Set) c1727Qp132222.b();
                    c7294sK0 = C7294sK0.j0;
                    IW1 d32222 = IW1.g.d(i21.p0.getApplicationContext());
                    i21.o0 = interfaceC7329sT12;
                    i21.R = v4112;
                    i21.S = ug111;
                    i21.T = str42;
                    i21.U = str45;
                    i21.V = context7;
                    i21.W = z717;
                    i21.X = atomicReference7;
                    i21.Y = c4536hI06;
                    i21.Z = c0157Bm26;
                    i21.a0 = str50;
                    i21.b0 = str49;
                    str52 = str48;
                    i21.c0 = str52;
                    str53 = str45;
                    i21.d0 = str47;
                    str47 = str47;
                    i21.e0 = str46;
                    i21.f0 = str51;
                    str46 = str46;
                    i21.g0 = set;
                    set = set;
                    i21.h0 = c7294sK0;
                    i21.i0 = interfaceC7329sT12;
                    c7294sK0 = c7294sK0;
                    z7 = z5;
                    i21.m0 = z7;
                    z5 = z7;
                    i21.n0 = 17;
                    B = d32222.B(i21);
                    enumC7579tT9 = enumC7579tT7;
                    if (B != enumC7579tT9) {
                    }
                }
                str46 = str44;
                c0157Bm26 = c0157Bm25;
                c4536hI06 = c4536hI05;
                v4112 = v4111;
                str47 = str41;
                interfaceC7329sT12 = interfaceC7329sT11;
                atomicReference7 = atomicReference6;
                str48 = str38;
                z717 = z716;
                str49 = str37;
                context7 = context6;
                str50 = str36;
                C1727Qp1 i422222 = AbstractC4068fQ2.i("", M30.N);
                if (SK1.b(a3)) {
                }
                C1727Qp1 c1727Qp1322222 = (C1727Qp1) a3;
                str51 = (String) c1727Qp1322222.a();
                set = (Set) c1727Qp1322222.b();
                c7294sK0 = C7294sK0.j0;
                IW1 d322222 = IW1.g.d(i21.p0.getApplicationContext());
                i21.o0 = interfaceC7329sT12;
                i21.R = v4112;
                i21.S = ug111;
                i21.T = str42;
                i21.U = str45;
                i21.V = context7;
                i21.W = z717;
                i21.X = atomicReference7;
                i21.Y = c4536hI06;
                i21.Z = c0157Bm26;
                i21.a0 = str50;
                i21.b0 = str49;
                str52 = str48;
                i21.c0 = str52;
                str53 = str45;
                i21.d0 = str47;
                str47 = str47;
                i21.e0 = str46;
                i21.f0 = str51;
                str46 = str46;
                i21.g0 = set;
                set = set;
                i21.h0 = c7294sK0;
                i21.i0 = interfaceC7329sT12;
                c7294sK0 = c7294sK0;
                z7 = z5;
                i21.m0 = z7;
                z5 = z7;
                i21.n0 = 17;
                B = d322222.B(i21);
                enumC7579tT9 = enumC7579tT7;
                if (B != enumC7579tT9) {
                }
                break;
            case TYPE_SINT32_VALUE:
                boolean z27 = this.m0;
                InterfaceC7329sT interfaceC7329sT24 = (InterfaceC7329sT) this.i0;
                ?? r7 = (InterfaceC0439Ef0) this.h0;
                set2 = (Set) this.g0;
                str55 = (String) this.f0;
                str54 = this.e0;
                str56 = (String) this.d0;
                str52 = (String) this.c0;
                str49 = (String) this.b0;
                str50 = (String) this.a0;
                c0157Bm26 = (C0157Bm2) this.Z;
                C4536hI0 c4536hI015 = (C4536hI0) this.Y;
                atomicReference8 = (AtomicReference) this.X;
                z718 = (Z71) this.W;
                context8 = (Context) this.V;
                str53 = (String) this.U;
                String str143 = this.T;
                ug112 = (UG1) this.S;
                v4113 = (V41) this.R;
                interfaceC7329sT12 = (InterfaceC7329sT) this.o0;
                try {
                    LX2.c(obj);
                    str5 = "PRICING plan live=";
                    enumC7579tT10 = enumC7579tT16;
                    str59 = str54;
                    atomicReference9 = atomicReference8;
                    v4112 = v4113;
                    interfaceC7329sT13 = interfaceC7329sT24;
                    i21 = this;
                    c4536hI08 = c4536hI015;
                    B = obj;
                    z6 = z27;
                    str42 = str143;
                    z719 = z718;
                    c7294sK03 = r7;
                    context9 = context8;
                    set3 = set2;
                    str57 = str53;
                    str58 = str55;
                    ug113 = ug112;
                    vu1 = (VU1) B;
                    Map map42 = AbstractC9182zs2.a;
                    b = AbstractC9182zs2.b(v4112.h);
                    LV a152 = AbstractC7349sY.a();
                    str61 = str56;
                    E21 e212 = new E21(c4536hI08, null);
                    i21.o0 = interfaceC7329sT12;
                    i21.R = v4112;
                    i21.S = ug113;
                    i21.T = str42;
                    i21.U = str57;
                    i21.V = context9;
                    i21.W = z719;
                    i21.X = atomicReference9;
                    i21.Y = c4536hI08;
                    i21.Z = c0157Bm26;
                    i21.a0 = str50;
                    i21.b0 = str49;
                    i21.c0 = str52;
                    str56 = str61;
                    i21.d0 = str56;
                    str60 = str59;
                    i21.e0 = str60;
                    c4536hI07 = c4536hI08;
                    str62 = str58;
                    i21.f0 = str62;
                    str58 = str62;
                    set4 = set3;
                    i21.g0 = set4;
                    set3 = set4;
                    c7294sK04 = c7294sK03;
                    i21.h0 = c7294sK04;
                    c7294sK03 = c7294sK04;
                    interfaceC7329sT14 = interfaceC7329sT13;
                    i21.i0 = interfaceC7329sT14;
                    i21.j0 = b;
                    i21.k0 = vu1;
                    z8 = z6;
                    i21.m0 = z8;
                    z6 = z8;
                    i21.n0 = 18;
                    h6 = KX2.h(a152, e212, i21);
                    enumC7579tT8 = enumC7579tT10;
                    if (h6 != enumC7579tT8) {
                    }
                } catch (Throwable th56) {
                    th = th56;
                    i21 = this;
                    enumC7579tT8 = enumC7579tT16;
                    c4536hI07 = c4536hI015;
                    z6 = z27;
                    str42 = str143;
                    c7294sK02 = r7;
                    a4 = LX2.a(th);
                    enumC7579tT11 = enumC7579tT8;
                    z9 = z6;
                    atomicReference10 = atomicReference8;
                    z7111 = z718;
                    context11 = context8;
                    c4536hI09 = c4536hI07;
                    ug115 = ug112;
                    v4115 = v4113;
                    c7294sK03 = c7294sK02;
                    str66 = str53;
                    Set set14222222 = set2;
                    str67 = str42;
                    c0157Bm27 = c0157Bm26;
                    str68 = str50;
                    str69 = str49;
                    str70 = str52;
                    str71 = str56;
                    str72 = str54;
                    str73 = str55;
                    set5 = set14222222;
                    if (SK1.b(a4)) {
                    }
                    interfaceC0439Ef0 = (InterfaceC0439Ef0) a4;
                    ug116 = new UG1();
                    ug116.N = "";
                    str74 = str73;
                    tg1 = new TG1();
                    LV a142222222 = AbstractC7349sY.a();
                    C8973z21 c8973z212222222 = new C8973z21(v4115, context11, c4536hI09, ug116, tg1, null);
                    tg12 = tg1;
                    v4116 = v4115;
                    i21.o0 = v4116;
                    i21.R = ug115;
                    i21.S = str67;
                    i21.T = str66;
                    ug117 = ug115;
                    context12 = context11;
                    i21.U = context12;
                    i21.V = z7111;
                    i21.W = atomicReference10;
                    i21.X = c4536hI09;
                    i21.Y = c0157Bm27;
                    i21.Z = str68;
                    i21.a0 = str69;
                    i21.b0 = str70;
                    i21.c0 = str71;
                    i21.d0 = str72;
                    z7112 = z7111;
                    i21.e0 = str74;
                    str74 = str74;
                    set8 = set6;
                    i21.f0 = set8;
                    set6 = set8;
                    i21.g0 = interfaceC0439Ef0;
                    i21.h0 = ug116;
                    interfaceC0439Ef0 = interfaceC0439Ef0;
                    i21.i0 = tg12;
                    tg12 = tg12;
                    i21.j0 = null;
                    i21.k0 = null;
                    z10 = z9;
                    i21.m0 = z10;
                    z9 = z10;
                    i21.n0 = 19;
                    h7 = KX2.h(a142222222, c8973z212222222, i21);
                    enumC7579tT12 = enumC7579tT11;
                    if (h7 != enumC7579tT12) {
                    }
                }
                break;
            case TYPE_SINT64_VALUE:
                boolean z28 = this.m0;
                VU1 vu13 = this.k0;
                str64 = this.j0;
                InterfaceC7329sT interfaceC7329sT25 = (InterfaceC7329sT) this.i0;
                ?? r73 = (InterfaceC0439Ef0) this.h0;
                set2 = (Set) this.g0;
                str55 = (String) this.f0;
                str54 = this.e0;
                str56 = (String) this.d0;
                str52 = (String) this.c0;
                str49 = (String) this.b0;
                str50 = (String) this.a0;
                c0157Bm26 = (C0157Bm2) this.Z;
                C4536hI0 c4536hI016 = (C4536hI0) this.Y;
                atomicReference8 = (AtomicReference) this.X;
                z718 = (Z71) this.W;
                context8 = (Context) this.V;
                str53 = (String) this.U;
                str42 = this.T;
                ug112 = (UG1) this.S;
                v4113 = (V41) this.R;
                try {
                    LX2.c(obj);
                    h6 = obj;
                    str5 = "PRICING plan live=";
                    ug114 = ug112;
                    v4114 = v4113;
                    i21 = this;
                    enumC7579tT8 = enumC7579tT16;
                    context10 = context8;
                    str63 = str53;
                    set3 = set2;
                    str58 = str55;
                    vu12 = vu13;
                    z7110 = z718;
                    str65 = str42;
                    interfaceC7329sT15 = interfaceC7329sT25;
                    c7294sK03 = r73;
                    c4536hI07 = c4536hI016;
                    z6 = z28;
                    boolean booleanValue22 = ((Boolean) h6).booleanValue();
                    File file62 = W5.a;
                    EnumC2336Wl2 u2 = c4536hI07.u();
                    if (u2 != null) {
                        break;
                    }
                    W5.c(str5 + ((u2 != null || (name = u2.name()) == null) ? "none" : name.toLowerCase(Locale.ROOT)) + " remembered_promax=" + booleanValue22);
                    a4 = new D21(interfaceC7329sT15, str64, c4536hI07, booleanValue22, vu12);
                    enumC7579tT11 = enumC7579tT8;
                    str67 = str65;
                    c0157Bm27 = c0157Bm26;
                    z7111 = z7110;
                    z9 = z6;
                    atomicReference10 = atomicReference8;
                    set5 = set3;
                    c4536hI09 = c4536hI07;
                    context11 = context10;
                    str66 = str63;
                    ug115 = ug114;
                    v4115 = v4114;
                    str68 = str50;
                    str69 = str49;
                    str70 = str52;
                    str71 = str56;
                    str72 = str54;
                    str73 = str58;
                } catch (Throwable th57) {
                    th = th57;
                    i21 = this;
                    enumC7579tT8 = enumC7579tT16;
                    c4536hI07 = c4536hI016;
                    z6 = z28;
                    c7294sK02 = r73;
                    a4 = LX2.a(th);
                    enumC7579tT11 = enumC7579tT8;
                    z9 = z6;
                    atomicReference10 = atomicReference8;
                    z7111 = z718;
                    context11 = context8;
                    c4536hI09 = c4536hI07;
                    ug115 = ug112;
                    v4115 = v4113;
                    c7294sK03 = c7294sK02;
                    str66 = str53;
                    Set set142222222 = set2;
                    str67 = str42;
                    c0157Bm27 = c0157Bm26;
                    str68 = str50;
                    str69 = str49;
                    str70 = str52;
                    str71 = str56;
                    str72 = str54;
                    str73 = str55;
                    set5 = set142222222;
                    if (SK1.b(a4)) {
                    }
                    interfaceC0439Ef0 = (InterfaceC0439Ef0) a4;
                    ug116 = new UG1();
                    ug116.N = "";
                    str74 = str73;
                    tg1 = new TG1();
                    LV a1422222222 = AbstractC7349sY.a();
                    C8973z21 c8973z2122222222 = new C8973z21(v4115, context11, c4536hI09, ug116, tg1, null);
                    tg12 = tg1;
                    v4116 = v4115;
                    i21.o0 = v4116;
                    i21.R = ug115;
                    i21.S = str67;
                    i21.T = str66;
                    ug117 = ug115;
                    context12 = context11;
                    i21.U = context12;
                    i21.V = z7111;
                    i21.W = atomicReference10;
                    i21.X = c4536hI09;
                    i21.Y = c0157Bm27;
                    i21.Z = str68;
                    i21.a0 = str69;
                    i21.b0 = str70;
                    i21.c0 = str71;
                    i21.d0 = str72;
                    z7112 = z7111;
                    i21.e0 = str74;
                    str74 = str74;
                    set8 = set6;
                    i21.f0 = set8;
                    set6 = set8;
                    i21.g0 = interfaceC0439Ef0;
                    i21.h0 = ug116;
                    interfaceC0439Ef0 = interfaceC0439Ef0;
                    i21.i0 = tg12;
                    tg12 = tg12;
                    i21.j0 = null;
                    i21.k0 = null;
                    z10 = z9;
                    i21.m0 = z10;
                    z9 = z10;
                    i21.n0 = 19;
                    h7 = KX2.h(a1422222222, c8973z2122222222, i21);
                    enumC7579tT12 = enumC7579tT11;
                    if (h7 != enumC7579tT12) {
                    }
                }
                if (SK1.b(a4)) {
                }
                interfaceC0439Ef0 = (InterfaceC0439Ef0) a4;
                ug116 = new UG1();
                ug116.N = "";
                str74 = str73;
                tg1 = new TG1();
                LV a14222222222 = AbstractC7349sY.a();
                C8973z21 c8973z21222222222 = new C8973z21(v4115, context11, c4536hI09, ug116, tg1, null);
                tg12 = tg1;
                v4116 = v4115;
                i21.o0 = v4116;
                i21.R = ug115;
                i21.S = str67;
                i21.T = str66;
                ug117 = ug115;
                context12 = context11;
                i21.U = context12;
                i21.V = z7111;
                i21.W = atomicReference10;
                i21.X = c4536hI09;
                i21.Y = c0157Bm27;
                i21.Z = str68;
                i21.a0 = str69;
                i21.b0 = str70;
                i21.c0 = str71;
                i21.d0 = str72;
                z7112 = z7111;
                i21.e0 = str74;
                str74 = str74;
                set8 = set6;
                i21.f0 = set8;
                set6 = set8;
                i21.g0 = interfaceC0439Ef0;
                i21.h0 = ug116;
                interfaceC0439Ef0 = interfaceC0439Ef0;
                i21.i0 = tg12;
                tg12 = tg12;
                i21.j0 = null;
                i21.k0 = null;
                z10 = z9;
                i21.m0 = z10;
                z9 = z10;
                i21.n0 = 19;
                h7 = KX2.h(a14222222222, c8973z21222222222, i21);
                enumC7579tT12 = enumC7579tT11;
                if (h7 != enumC7579tT12) {
                }
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                boolean z29 = this.m0;
                tg13 = (TG1) this.i0;
                ug119 = (UG1) this.h0;
                interfaceC0439Ef02 = (InterfaceC0439Ef0) this.g0;
                set7 = (Set) this.f0;
                str75 = this.e0;
                str72 = (String) this.d0;
                str71 = (String) this.c0;
                str70 = (String) this.b0;
                str69 = (String) this.a0;
                str68 = (String) this.Z;
                C0157Bm2 c0157Bm213 = (C0157Bm2) this.Y;
                c4536hI010 = (C4536hI0) this.X;
                atomicReference11 = (AtomicReference) this.W;
                z7113 = (Z71) this.V;
                context13 = (Context) this.U;
                str66 = this.T;
                str67 = (String) this.S;
                ug118 = (UG1) this.R;
                v4117 = (V41) this.o0;
                try {
                    LX2.c(obj);
                    h7 = obj;
                    i21 = this;
                    enumC7579tT12 = enumC7579tT16;
                    c0157Bm28 = c0157Bm213;
                    z9 = z29;
                    a5 = (EnumC4457gz0) h7;
                } catch (Throwable th58) {
                    th = th58;
                    i21 = this;
                    enumC7579tT12 = enumC7579tT16;
                    c0157Bm28 = c0157Bm213;
                    z9 = z29;
                    a5 = LX2.a(th);
                    enumC7579tT13 = enumC7579tT12;
                    String str1222222 = str69;
                    String str1232222 = str71;
                    atomicReference12 = atomicReference11;
                    set9 = set7;
                    c0157Bm29 = c0157Bm28;
                    ug120 = ug118;
                    serializable = a5;
                    v4118 = v4117;
                    interfaceC0439Ef03 = interfaceC0439Ef02;
                    tg14 = tg13;
                    context14 = context13;
                    str76 = str72;
                    c4536hI011 = c4536hI010;
                    str77 = str75;
                    UG1 ug1262222 = ug119;
                    str78 = str68;
                    String str1242222 = str70;
                    z7114 = z7113;
                    a6 = SK1.a(serializable);
                    if (SK1.b(serializable)) {
                    }
                    enumC4457gz0 = (EnumC4457gz0) serializable;
                    if (enumC4457gz0 == null) {
                    }
                    enumC4457gz02 = enumC4457gz0;
                    if (a6 == null) {
                    }
                    if (tg14.N <= 0) {
                    }
                    enumC7579tT14 = enumC7579tT13;
                    context15 = context14;
                    str82 = str81;
                    str83 = str77;
                    v4119 = v4118;
                    str84 = str80;
                    c0157Bm210 = c0157Bm29;
                    atomicReference13 = atomicReference12;
                    set10 = set9;
                    str85 = str76;
                    interfaceC0439Ef04 = interfaceC0439Ef03;
                    enumC4457gz03 = enumC4457gz02;
                    z11 = z9;
                    ug121 = ug120;
                    z7115 = z7114;
                    str86 = str79;
                    AtomicInteger atomicInteger22222 = AbstractC8766yD0.a;
                    String str12522222 = str83;
                    String str12622222 = str85;
                    String str12722222 = str86;
                    String str12822222 = str84;
                    AbstractC8766yD0.c("t0.5", "pre-socket-done reconnect=" + i21.q0);
                    if (!i21.p0.i2) {
                    }
                    return C0589Fq2.a;
                }
                enumC7579tT13 = enumC7579tT12;
                String str12222222 = str69;
                String str12322222 = str71;
                atomicReference12 = atomicReference11;
                set9 = set7;
                c0157Bm29 = c0157Bm28;
                ug120 = ug118;
                serializable = a5;
                v4118 = v4117;
                interfaceC0439Ef03 = interfaceC0439Ef02;
                tg14 = tg13;
                context14 = context13;
                str76 = str72;
                c4536hI011 = c4536hI010;
                str77 = str75;
                UG1 ug12622222 = ug119;
                str78 = str68;
                String str12422222 = str70;
                z7114 = z7113;
                a6 = SK1.a(serializable);
                if (SK1.b(serializable)) {
                }
                enumC4457gz0 = (EnumC4457gz0) serializable;
                if (enumC4457gz0 == null) {
                }
                enumC4457gz02 = enumC4457gz0;
                if (a6 == null) {
                }
                if (tg14.N <= 0) {
                    break;
                }
                enumC7579tT14 = enumC7579tT13;
                context15 = context14;
                str82 = str81;
                str83 = str77;
                v4119 = v4118;
                str84 = str80;
                c0157Bm210 = c0157Bm29;
                atomicReference13 = atomicReference12;
                set10 = set9;
                str85 = str76;
                interfaceC0439Ef04 = interfaceC0439Ef03;
                enumC4457gz03 = enumC4457gz02;
                z11 = z9;
                ug121 = ug120;
                z7115 = z7114;
                str86 = str79;
                AtomicInteger atomicInteger222222 = AbstractC8766yD0.a;
                String str125222222 = str83;
                String str126222222 = str85;
                String str127222222 = str86;
                String str128222222 = str84;
                AbstractC8766yD0.c("t0.5", "pre-socket-done reconnect=" + i21.q0);
                if (!i21.p0.i2) {
                }
                return C0589Fq2.a;
            case 20:
                boolean z30 = this.m0;
                EnumC4457gz0 enumC4457gz07 = (EnumC4457gz0) this.h0;
                interfaceC0439Ef05 = (InterfaceC0439Ef0) this.g0;
                set11 = (Set) this.f0;
                str89 = this.e0;
                str94 = (String) this.d0;
                str91 = (String) this.c0;
                str88 = (String) this.b0;
                str87 = (String) this.a0;
                str92 = (String) this.Z;
                c0157Bm211 = (C0157Bm2) this.Y;
                c4536hI012 = (C4536hI0) this.X;
                atomicReference14 = (AtomicReference) this.W;
                z7115 = (Z71) this.V;
                z11 = z30;
                context16 = (Context) this.U;
                str93 = this.T;
                str90 = (String) this.S;
                ug122 = (UG1) this.R;
                V41 v4131 = (V41) this.o0;
                LX2.c(obj);
                v4120 = v4131;
                h8 = obj;
                i21 = this;
                enumC7579tT15 = enumC7579tT16;
                enumC4457gz04 = enumC4457gz07;
                if (((Boolean) h8).booleanValue()) {
                }
                enumC7579tT14 = enumC7579tT15;
                str82 = str87;
                str78 = str92;
                c4536hI011 = c4536hI012;
                context15 = context16;
                ug121 = ug122;
                v4119 = v4120;
                enumC4457gz03 = enumC4457gz05;
                str83 = str89;
                str86 = str91;
                c0157Bm210 = c0157Bm211;
                str67 = str90;
                set10 = set13;
                str85 = str94;
                str66 = str93;
                interfaceC0439Ef04 = interfaceC0439Ef07;
                AtomicReference atomicReference172 = atomicReference14;
                str84 = str88;
                atomicReference13 = atomicReference172;
                AtomicInteger atomicInteger2222222 = AbstractC8766yD0.a;
                String str1252222222 = str83;
                String str1262222222 = str85;
                String str1272222222 = str86;
                String str1282222222 = str84;
                AbstractC8766yD0.c("t0.5", "pre-socket-done reconnect=" + i21.q0);
                if (!i21.p0.i2) {
                }
                return C0589Fq2.a;
            case 21:
                YJ0 yj07 = (YJ0) this.i0;
                EnumC4457gz0 enumC4457gz08 = (EnumC4457gz0) this.h0;
                InterfaceC0439Ef0 interfaceC0439Ef08 = (InterfaceC0439Ef0) this.g0;
                Set set15 = (Set) this.f0;
                String str144 = this.e0;
                str101 = (String) this.d0;
                str102 = (String) this.c0;
                String str145 = (String) this.b0;
                String str146 = (String) this.a0;
                String str147 = (String) this.Z;
                c0157Bm212 = (C0157Bm2) this.Y;
                C4536hI0 c4536hI017 = (C4536hI0) this.X;
                atomicReference15 = (AtomicReference) this.W;
                z7116 = (Z71) this.V;
                Context context21 = (Context) this.U;
                String str148 = this.T;
                String str149 = (String) this.S;
                UG1 ug132 = (UG1) this.R;
                v4121 = (V41) this.o0;
                LX2.c(obj);
                interfaceC0439Ef06 = interfaceC0439Ef08;
                set12 = set15;
                str100 = str144;
                str99 = str145;
                context17 = context21;
                str95 = str146;
                str96 = str147;
                yj02 = yj07;
                str97 = str148;
                str98 = str149;
                ug123 = ug132;
                enumC4457gz03 = enumC4457gz08;
                c4536hI013 = c4536hI017;
                i21 = this;
                t0 = obj;
                x7 = (X7) t0;
                i21.p0.l4 = c0157Bm212;
                MayaForegroundService mayaForegroundService322 = i21.p0;
                WW0 ww052 = mayaForegroundService322.F3;
                EnumC0392Dt1 enumC0392Dt142 = mayaForegroundService322.J2;
                if (!i21.r0) {
                }
                String str1322 = str102;
                if (!i21.q0) {
                }
                i21.p0.H2 = str133 == null;
                C2172Uw2 c2172Uw222 = C2172Uw2.a;
                String s32 = C2172Uw2.s();
                String b12 = MayaForegroundService.b1(i21.p0);
                if (i21.r0) {
                }
                String j52 = AbstractC3830eU.j(s32, b12, str103);
                String k32 = B02.g.i(i21.p0.getApplicationContext()).k();
                if (x7 == null) {
                }
                if (!i21.r0) {
                }
                boolean z222 = i21.r0;
                MayaForegroundService mayaForegroundService332 = i21.p0;
                Z71 z71172 = z7116;
                U41 u4132 = new U41(context17, v4121, str98, c0157Bm212, ww052, enumC0392Dt142, str97, str1322, str95, new C2824aT(z222, mayaForegroundService332, v4121, 5), new C2824aT(mayaForegroundService332, atomicReference15, z222, 6), str133, new C3783eI0(c4536hI013, 1), j52, k32, str100, set12, interfaceC0439Ef06, str99, new C2824aT(z222, c4536hI013, str101, 7), str96, new C6343oW0(mayaForegroundService332, 24), new LW0(mayaForegroundService332, 24), enumC4457gz06, z222, yj02, x7);
                u4132.a0();
                mayaForegroundService322.O = u4132;
                i21.p0.S2 = yj02;
                MayaForegroundService mayaForegroundService342 = i21.p0;
                YJ0 yj062 = YJ0.FAST;
                mayaForegroundService342.p2 = !v4121.s0.equals("gemini-3.8-live") ? YJ0.LIVE_38 : v4121.q0 ? YJ0.CONVERSATION : YJ0.FAST;
                i21.p0.T2 = true;
                MayaForegroundService mayaForegroundService352 = i21.p0;
                Context applicationContext62 = mayaForegroundService352.getApplicationContext();
                str104 = v4121.b0;
                UU1 uu132 = IW1.g;
                if (str104 == null) {
                }
                uu132.getClass();
                g2 = UU1.g(str104);
                str105 = g2.c;
                str106 = g2.g;
                if (str106 != null) {
                    break;
                }
                str106 = "hi-IN";
                if (!g2.e) {
                }
                str105 = str106;
                if (AbstractC6177nr0.g(!str105.equalsIgnoreCase("en-IN") ? Collections.singletonList("en-IN") : TK.m(str105, "en-IN"))) {
                }
                z12 = false;
                mayaForegroundService352.U2 = z12;
                MayaForegroundService mayaForegroundService3622 = i21.p0;
                if (x7 != null) {
                }
                if (e == null) {
                }
                mayaForegroundService3622.V2 = e;
                MayaForegroundService mayaForegroundService3722 = i21.p0;
                String str13422 = v4121.b0;
                uu132.getClass();
                mayaForegroundService3722.l3 = UU1.g(str13422);
                MayaForegroundService.g1(i21.p0);
                if (i21.p0.t0) {
                }
                if (x7 != null) {
                }
                as10 = i21.p0.N;
                KX2.d(as10, AbstractC7349sY.a(), 0, new C6474p21(z71172, null), 2);
                as11 = i21.p0.N;
                KX2.d(as11, null, 0, new C6724q21(ug124, i21.p0, v4121, c4536hI013, null), 3);
                MayaForegroundService.f1(i21.p0);
                MayaForegroundService.d1(i21.p0, v4121.b0);
                MayaForegroundService.e1(i21.p0);
                i21.p0.E2();
                as12 = i21.p0.N;
                KX2.d(as12, null, 0, new C6973r21(i21.p0, null), 3);
                InterfaceC0543Ff0 interfaceC0543Ff022 = MayaNotificationListener.N;
                MayaNotificationListener.N = new C6343oW0(i21.p0, 25);
                as13 = i21.p0.N;
                KX2.d(as13, null, 0, new C7223s21(i21.p0, null), 3);
                c1727Qp1 = i21.p0.u2;
                if (c1727Qp1 != null) {
                }
                str107 = i21.p0.K2;
                if (str107 != null) {
                }
                z13 = i21.p0.e0;
                if (z13) {
                }
                z14 = i21.p0.n0;
                if (z14) {
                }
                return C0589Fq2.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
