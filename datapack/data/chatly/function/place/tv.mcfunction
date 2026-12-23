summon minecraft:item_display ~ ~1 ~ {Tags:["chatly_gadget","chatly_tv"],item:{id:"minecraft:paper",count:1,components:{"minecraft:item_model":"chatly_gadgets:smart_tv"}}}
tellraw @s {"text":"Телевизор размещён рядом с тобой.","color":"aqua"}
