package defpackage;

import com.getmaya.android.R;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;

/* renamed from: Fn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0576Fn1 {
    HUD_RED("hud_red", 20000, R.string.shell_orb_style_hud_red, R.string.shell_orb_style_hud_red_tagline, -1),
    MAYA_2047("maya_2047", 15000, R.string.shell_orb_style_maya_2047, R.string.shell_orb_style_maya_2047_tagline, -1),
    NOVA_HUD("nova_hud", 9000, R.string.shell_orb_style_nova_hud, R.string.shell_orb_style_nova_hud_tagline, -1),
    NEURAL_CORE("neural_core", 12000, R.string.shell_orb_style_neural_core, R.string.shell_orb_style_neural_core_tagline, -1),
    SHARD("shard", 14000, R.string.shell_orb_style_shard, R.string.shell_orb_style_shard_tagline, -1),
    LIQUID_CORE("liquid_core", 11000, R.string.shell_orb_style_liquid_core, R.string.shell_orb_style_liquid_core_tagline, -1),
    PULSE_REACTOR("pulse_reactor", 20000, R.string.shell_orb_style_pulse_reactor, R.string.shell_orb_style_pulse_reactor_tagline, -1),
    PARTICLE_SWARM("particle_swarm", 16000, R.string.shell_orb_style_particle_swarm, R.string.shell_orb_style_particle_swarm_tagline, -1),
    FRIDAY("friday", 4800, R.string.shell_orb_style_friday, R.string.shell_orb_style_friday_tagline, -1),
    /* JADX INFO: Fake field, exist only in values array */
    NOVA_3D("nova_3d", ModuleDescriptor.MODULE_VERSION, R.string.shell_orb_style_nova_3d, R.string.shell_orb_style_nova_3d_tagline, 0),
    /* JADX INFO: Fake field, exist only in values array */
    JARVIS_3D("jarvis_3d", ModuleDescriptor.MODULE_VERSION, R.string.shell_orb_style_jarvis_3d, R.string.shell_orb_style_jarvis_3d_tagline, 1),
    /* JADX INFO: Fake field, exist only in values array */
    ULTRON_3D("ultron_3d", ModuleDescriptor.MODULE_VERSION, R.string.shell_orb_style_ultron_3d, R.string.shell_orb_style_ultron_3d_tagline, 2);

    public final String N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public static final EnumC0576Fn1 S = HUD_RED;

    EnumC0576Fn1(String str, int i, int i2, int i3, int i4) {
        this.N = str;
        this.O = i;
        this.P = i2;
        this.Q = i3;
        this.R = i4;
    }

    public final EnumC0576Fn1 a() {
        switch (ordinal()) {
            case 9:
                return NOVA_HUD;
            case 10:
                return NEURAL_CORE;
            case 11:
                return SHARD;
            default:
                return this;
        }
    }

    public final EnumC0576Fn1 b(boolean z) {
        return (this.R < 0 || z) ? this : a();
    }
}
