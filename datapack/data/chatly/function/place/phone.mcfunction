summon minecraft:item_display ~ ~1 ~ {Tags:["chatly_gadget","chatly_phone"],item:{id:"minecraft:paper",count:1,components:{"minecraft:item_model":"chatly_gadgets:smartphone"}}}
summon minecraft:interaction ~ ~1 ~ {Tags:["chatly_gadget_hitbox","chatly_phone_hitbox"],width:1.0f,height:1.0f,response:1b}
tellraw @s {"text":"Смартфон размещён. Нажми ПКМ по нему!","color":"aqua"}