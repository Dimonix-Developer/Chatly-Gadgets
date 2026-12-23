summon minecraft:item_display ~ ~1 ~ {Tags:["chatly_gadget","chatly_camera"],item:{id:"minecraft:paper",count:1,components:{"minecraft:item_model":"chatly_gadgets:security_camera"}}}
tellraw @s {"text":"Камера размещена рядом с тобой.","color":"aqua"}
