package dev.isxander.controlify.gui.controllers;

import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.controller.ValueFormatter;
//? if >=26 {
import dev.isxander.yacl3.gui.controllers.string.IStringController;
//?} else {
/*import dev.isxander.yacl3.gui.controllers.string.StringController;
*///?}
import net.minecraft.network.chat.Component;

//? if >=26 {
public class FormattableStringController implements IStringController<String> {
//?} else {
/*public class FormattableStringController extends StringController {
*///?}
    private final ValueFormatter<String> formatter;
    //? if >=26 {
    private final Option<String> option;
    //?}

    /**
     * Constructs a string controller
     *
     * @param option bound option
     * @param formatter the formatter to use
     */
    public FormattableStringController(Option<String> option, ValueFormatter<String> formatter) {
        //? if >=26 {
        this.option = option;
        //?} else {
        /* 
        super(option);
        *///?}
        this.formatter = formatter;
    }

    @Override
    public Component formatValue() {
        //? if >=26 {
        return formatter.format(option.requestedValue());
        //?} else {
        /* 
        return formatter.format(getString());
        *///?}
    }
    
    //? if >=26 {
    @Override
    public Option<String> option() {
        return option;
    }

    @Override
    public String getString() {
        return option.requestedValue();
    }

    @Override
    public void setFromString(String value) {
        option.requestSet(value);
    }
    //?}
}
