package baseclient.gg.dhyeybg.baseclient.module;

import java.util.ArrayList;

import baseclient.gg.dhyeybg.baseclient.module.combat.*;
import baseclient.gg.dhyeybg.baseclient.module.movement.*;
import baseclient.gg.dhyeybg.baseclient.module.render.*;
import baseclient.gg.dhyeybg.baseclient.module.fun.*;
import baseclient.gg.dhyeybg.baseclient.module.client.*;

public class ModuleManager {

    public ArrayList<Module> modules;

    public ModuleManager() {
        modules = new ArrayList<Module>();
        this.modules.add(new ClickGUI());
        this.modules.add(new HUD());
        this.modules.add(new FullBright());
        this.modules.add(new FPS());
        this.modules.add(new Coordinates());
        this.modules.add(new Sprint());
        this.modules.add(new AutoSneak());
        this.modules.add(new AutoWalk());
        this.modules.add(new Velocity());
        this.modules.add(new KillAuraTest());
        this.modules.add(new Zoom());
        this.modules.add(new Spin());
    }

    public Module getModule(String name) {
        for (Module module : this.modules) {
            if (module.getName().equalsIgnoreCase(name)) {
                return module;
            }
        }
        return null;
    }

    public ArrayList<Module> getModuleList() {
        return this.modules;
    }

    public ArrayList<Module> getModulesInCategory(Category category) {
        ArrayList<Module> result = new ArrayList<Module>();
        for (Module module : this.modules) {
            if (module.getCategory() == category) {
                result.add(module);
            }
        }
        return result;
    }
}
