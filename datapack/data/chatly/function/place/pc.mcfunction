summon minecraft:item_display ~ ~1 ~ {Tags:["chatly_gadget","chatly_pc"],item:{id:"minecraft:paper",count:1,components:{"minecraft:item_model":"chatly_gadgets:desktop_pc"}}}
tellraw @s {"text":"Компьютер размещён рядом с тобой.","color":"aqua"}
