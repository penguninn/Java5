from enum import Enum
from typing import final
from tortoise import models
from tortoise.models import Model
from tortoise import fields
from tortoise import Tortoise
from mimesis import Datetime
from mimesis.locales import Locale
import asyncio

fake_datetime = Datetime(locale=Locale.EN)


class AccoutStatus(Enum):
    ACTICE = "ACTICE"
    BANNED = "BANNED"
    INACTIVE = "INACTIVE"


class Product(Model):
    created_date = fields.DatetimeField(null=True)

    def __str__(self):
        return self.name


async def init():
    try:
        await Tortoise.init(
            db_url="mysql://root:1234@localhost:3306/asm",
            modules={"models": ["__main__"]},
            # modules={"models": ["models"]},
        )
        await Tortoise.generate_schemas(safe=True)
        print(f"connect successfull")

        products = await Product.all()
        for product in products:
            product.created_date = fake_datetime.datetime(start=2024, end=2025)
        await Product.bulk_update(products, fields=["created_date"])
        print("update product successfull")
    except Exception as e:
        print(f"connect error: {e}")
    finally:
        await close()


async def close():
    await Tortoise.close_connections()


if __name__ == "__main__":
    asyncio.run(init())
