
package com.catlean.manager;

import com.catlean.module.Category;
import com.catlean.module.Module;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {

    private final List<Module> modules = new ArrayList<>();

    public void register(Module module) {
        modules.add(module);
    }

    public List<Module> getModules() {
        return List.copyOf(modules);
    }

    public List<Module> getModules(Category category) {
        return modules.stream()
                .filter(m -> m.getCategory() == category)
                .toList();
    }

    public int getEnabledCount() {
        return (int) modules.stream()
                .filter(Module::isEnabled)
                .count();
    }
}
