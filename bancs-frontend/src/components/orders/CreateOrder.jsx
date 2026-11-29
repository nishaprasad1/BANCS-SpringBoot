import { useState } from "react";

import {
    createOrder
} from "../../services/orderService";

function CreateOrder() {

    const [custId, setCustId] =
        useState("");

    const [isin, setIsin] =
        useState("");

    const [ordrType, setOrdrType] =
        useState("");

    const [amtQty, setAmtQty] =
        useState("");

    const [price, setPrice] =
        useState("");

    const [orderResponse, setOrderResponse] =
        useState(null);

    const saveOrder = () => {

        let order = {

            cust_id: Number(custId),

            isin: isin,

            Ordr_typ: ordrType,

            amt_qty: Number(amtQty),

            price: Number(price)

        };

        createOrder(order)

            .then(response => {

                setOrderResponse(
                    response.data
                );

            })

            .catch(error => {

                console.log(error);

                alert(
                    "Order Creation Failed"
                );

            });

    };

    return (

        <div className="card">

            <h2>
                Create Order
            </h2>

            <input
                placeholder="Customer ID"
                value={custId}
                onChange={(e)=>
                    setCustId(
                        e.target.value
                    )
                }
            />

            <input
                placeholder="ISIN"
                value={isin}
                onChange={(e)=>
                    setIsin(
                        e.target.value
                    )
                }
            />

            <select
                value={ordrType}
                onChange={(e)=>
                    setOrdrType(
                        e.target.value
                    )
                }
            >

                <option value="">
                    Select Order Type
                </option>

                <option value="BUY">
                    BUY
                </option>

                <option value="SELL">
                    SELL
                </option>

            </select>

            <input
                placeholder="Quantity"
                value={amtQty}
                onChange={(e)=>
                    setAmtQty(
                        e.target.value
                    )
                }
            />

            <input
                placeholder="Price"
                value={price}
                onChange={(e)=>
                    setPrice(
                        e.target.value
                    )
                }
            />

            <button
                onClick={saveOrder}
            >
                Place Order
            </button>

            {
                orderResponse && (

                    <div
                        className="result-card"
                    >

                        <h3>
                            Order Details
                        </h3>

                        <p>
                            Order ID :
                            {
                                orderResponse.orderId
                            }
                        </p>

                        <p>
                            Customer ID :
                            {
                                orderResponse.cust_id
                            }
                        </p>

                        <p>
                            Customer Name :
                            {
                                orderResponse.cust_name
                            }
                        </p>

                        <p>
                            ISIN :
                            {
                                orderResponse.isin
                            }
                        </p>

                        <p>
                            Short Name :
                            {
                                orderResponse.shrtName
                            }
                        </p>

                        <p>
                            Order Type :
                            {
                                orderResponse.Ordr_typ
                            }
                        </p>

                        <p>
                            Quantity :
                            {
                                orderResponse.amt_qty
                            }
                        </p>

                        <p>
                            Price :
                            {
                                orderResponse.price
                            }
                        </p>

                        <p>
                            Order Value :
                            {
                                orderResponse.ordervalue
                            }
                        </p>

                        <p>
                            Order Date :
                            {
                                orderResponse.orderDate
                            }
                        </p>

                    </div>

                )
            }

        </div>

    );

}

export default CreateOrder;