package com.vanta.module.visual;

import com.vanta.module.*;

public class ESP extends Module {
    public final Setting box    = add(new Setting("Box", true));
    public final Setting tracer = add(new Setting("Tracer", true));
    public final Setting range  = add(new Setting("Range", 64, 16, 128, 4));
    public ESP() { super("ESP", Category.VISUAL); }
}
