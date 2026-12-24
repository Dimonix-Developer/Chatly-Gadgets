summon minecraft:item_display ~ ~1 ~ {Tags:["chatly_gadget","chatly_pc"],item:{id:"minecraft:paper",count:1,components:{"minecraft:item_model":"chatly_gadgets:desktop_pc"}}}
summon minecraft:interaction ~ ~1 ~ {Tags:["chatly_gadget_hitbox","chatly_pc_hitbox"],width:1.0f,height:1.0f,response:1b}
tellraw @s {"text":"Компьютер размещён. Нажми ПКМ по нему!","color":"aqua"}