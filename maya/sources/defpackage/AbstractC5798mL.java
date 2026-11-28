package defpackage;

import android.graphics.ColorSpace;
import java.util.function.DoubleUnaryOperator;

/* renamed from: mL, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5798mL {
    public static final ColorSpace a(AbstractC5047jL abstractC5047jL) {
        C4298gL1 c4298gL1;
        ColorSpace.Rgb.TransferParameters transferParameters;
        ColorSpace.Rgb rgb;
        if (TX2.b(abstractC5047jL, C6048nL.c)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (TX2.b(abstractC5047jL, C6048nL.o)) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (TX2.b(abstractC5047jL, C6048nL.p)) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (TX2.b(abstractC5047jL, C6048nL.m)) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (TX2.b(abstractC5047jL, C6048nL.h)) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (TX2.b(abstractC5047jL, C6048nL.g)) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (TX2.b(abstractC5047jL, C6048nL.r)) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (TX2.b(abstractC5047jL, C6048nL.q)) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (TX2.b(abstractC5047jL, C6048nL.i)) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (TX2.b(abstractC5047jL, C6048nL.j)) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (TX2.b(abstractC5047jL, C6048nL.e)) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (TX2.b(abstractC5047jL, C6048nL.f)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (TX2.b(abstractC5047jL, C6048nL.d)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (TX2.b(abstractC5047jL, C6048nL.k)) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (TX2.b(abstractC5047jL, C6048nL.n)) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (TX2.b(abstractC5047jL, C6048nL.l)) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (!(abstractC5047jL instanceof C4298gL1)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        C4298gL1 c4298gL12 = (C4298gL1) abstractC5047jL;
        float[] a = c4298gL12.d.a();
        C0165Bo2 c0165Bo2 = c4298gL12.g;
        if (c0165Bo2 != null) {
            c4298gL1 = c4298gL12;
            transferParameters = new ColorSpace.Rgb.TransferParameters(c0165Bo2.b, c0165Bo2.c, c0165Bo2.d, c0165Bo2.e, c0165Bo2.f, c0165Bo2.g, c0165Bo2.a);
        } else {
            c4298gL1 = c4298gL12;
            transferParameters = null;
        }
        if (transferParameters != null) {
            rgb = new ColorSpace.Rgb(abstractC5047jL.a, c4298gL1.h, a, transferParameters);
        } else {
            C4298gL1 c4298gL13 = c4298gL1;
            String str = abstractC5047jL.a;
            final C4047fL1 c4047fL1 = c4298gL13.l;
            final int i = 0;
            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator(c4047fL1, i) { // from class: kL
                public final /* synthetic */ int a;
                public final /* synthetic */ InterfaceC0543Ff0 b;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.a = i;
                    this.b = (InterfaceC0543Ff0) c4047fL1;
                }

                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d) {
                    switch (this.a) {
                        case 0:
                            return ((Number) this.b.l(Double.valueOf(d))).doubleValue();
                        default:
                            return ((Number) this.b.l(Double.valueOf(d))).doubleValue();
                    }
                }
            };
            final C4047fL1 c4047fL12 = c4298gL13.o;
            final int i2 = 1;
            C4298gL1 c4298gL14 = (C4298gL1) abstractC5047jL;
            rgb = new ColorSpace.Rgb(str, c4298gL13.h, a, doubleUnaryOperator, new DoubleUnaryOperator(c4047fL12, i2) { // from class: kL
                public final /* synthetic */ int a;
                public final /* synthetic */ InterfaceC0543Ff0 b;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.a = i2;
                    this.b = (InterfaceC0543Ff0) c4047fL12;
                }

                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d) {
                    switch (this.a) {
                        case 0:
                            return ((Number) this.b.l(Double.valueOf(d))).doubleValue();
                        default:
                            return ((Number) this.b.l(Double.valueOf(d))).doubleValue();
                    }
                }
            }, c4298gL14.e, c4298gL14.f);
        }
        return rgb;
    }

    public static final AbstractC5047jL b(final ColorSpace colorSpace) {
        C5519lD2 c5519lD2;
        C5519lD2 c5519lD22;
        C0165Bo2 c0165Bo2;
        int id = colorSpace.getId();
        if (id == ColorSpace.Named.SRGB.ordinal()) {
            return C6048nL.c;
        }
        if (id == ColorSpace.Named.ACES.ordinal()) {
            return C6048nL.o;
        }
        if (id == ColorSpace.Named.ACESCG.ordinal()) {
            return C6048nL.p;
        }
        if (id == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return C6048nL.m;
        }
        if (id == ColorSpace.Named.BT2020.ordinal()) {
            return C6048nL.h;
        }
        if (id == ColorSpace.Named.BT709.ordinal()) {
            return C6048nL.g;
        }
        if (id == ColorSpace.Named.CIE_LAB.ordinal()) {
            return C6048nL.r;
        }
        if (id == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return C6048nL.q;
        }
        if (id == ColorSpace.Named.DCI_P3.ordinal()) {
            return C6048nL.i;
        }
        if (id == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return C6048nL.j;
        }
        if (id == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return C6048nL.e;
        }
        if (id == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return C6048nL.f;
        }
        if (id == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return C6048nL.d;
        }
        if (id == ColorSpace.Named.NTSC_1953.ordinal()) {
            return C6048nL.k;
        }
        if (id == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return C6048nL.n;
        }
        if (id == ColorSpace.Named.SMPTE_C.ordinal()) {
            return C6048nL.l;
        }
        if (!(colorSpace instanceof ColorSpace.Rgb)) {
            return C6048nL.c;
        }
        ColorSpace.Rgb rgb = (ColorSpace.Rgb) colorSpace;
        ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
        if (rgb.getWhitePoint().length == 3) {
            float f = rgb.getWhitePoint()[0];
            float f2 = rgb.getWhitePoint()[1];
            float f3 = f + f2 + rgb.getWhitePoint()[2];
            c5519lD2 = new C5519lD2(f / f3, f2 / f3);
        } else {
            c5519lD2 = new C5519lD2(rgb.getWhitePoint()[0], rgb.getWhitePoint()[1]);
        }
        C5519lD2 c5519lD23 = c5519lD2;
        if (transferParameters != null) {
            c5519lD22 = c5519lD23;
            c0165Bo2 = new C0165Bo2(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f);
        } else {
            c5519lD22 = c5519lD23;
            c0165Bo2 = null;
        }
        String name = rgb.getName();
        float[] primaries = rgb.getPrimaries();
        float[] transform = rgb.getTransform();
        final int i = 0;
        CZ cz = new CZ() { // from class: lL
            @Override // defpackage.CZ
            public final double d(double d) {
                switch (i) {
                    case 0:
                        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d);
                    default:
                        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d);
                }
            }
        };
        final int i2 = 1;
        return new C4298gL1(name, primaries, c5519lD22, transform, cz, new CZ() { // from class: lL
            @Override // defpackage.CZ
            public final double d(double d) {
                switch (i2) {
                    case 0:
                        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d);
                    default:
                        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d);
                }
            }
        }, colorSpace.getMinValue(0), colorSpace.getMaxValue(0), c0165Bo2, rgb.getId());
    }
}
