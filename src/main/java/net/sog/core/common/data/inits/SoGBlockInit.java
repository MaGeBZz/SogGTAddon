package net.sog.core.common.data.inits;

import net.sog.core.common.blocks.SoGActiveCasings;
import net.sog.core.common.data.block.*;

public class SoGBlockInit {

    public static void init() {
        SoGBlocksAndCoils.init();
        SoGTransparentBlocks.init();
        SoGCasings.init();
        SoGBlocksBattery.init();
        SoGActiveCasings.init();
    }
}
