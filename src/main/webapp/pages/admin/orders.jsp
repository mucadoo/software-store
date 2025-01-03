<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div id=body-section style=display:none>
    <div id=left-menu>
        <ul>
            <li class=active><a class=shopping-16 href="">Orders</a>
            <li><a class=widgets-16 href="FrontControllerServlet?action=products">Products</a>
            <li><a class=profile-16 href="FrontControllerServlet?action=customers">Customers</a>
        </ul>
        <div class=clearfix></div>
    </div>
    <div id=content-container>
        <div id=content>
            <div>
                <div class=box-element>
                    <div class=box-head><span class=forms-16></span>
                        <h3 id=boxText>Add Order</h3><a class=collapsable href=""></a></div>
                    <div class="box-content no-padding">
                        <form action="" class=i-validate id=order-form method>
                            <fieldset>
                                <section>
                                    <div class=section-left-s><label for="select">Client</label></div>
                                    <div class=section-right>
                                        <div class=section-input><select class="i-select required"
                                                                         data-placeholder="choose a client..." id="cmbCli"
                                                                         name="cmbCli" tabindex="1">
                                            <option value=""></option>
                                            <c:forEach var="c" items="${clientList}">
                                                <option value="${c.clientId}">${c.taxId} (${c.name})</option>
                                            </c:forEach></select></div>
                                        </div>
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <div class=section-left-s><label for="select">Product</label></div>
                                    <div class=section-right>
                                        <div class=section-input><select class=i-select
                                                                         data-placeholder="choose a product..."
                                                                         id=cmbProd name=cmbProd tabindex=1>
                                            <option value=""></option>
                                            <c:forEach var="p" items="${listaProd}">
                                                <option value="${p.productId}" price="${p.price}"
                                                        quantity="${p.stock.availableQuantity}">${p.name} (${p.price})
                                                </option>
                                            </c:forEach></select></div>
                                    </div>
                                    <div class=section-left-s><label for=textQtde>Qty.</label></div>
                                    <div class=section-right>
                                        <div class=section-input><input id=textQtde class=i-text name=quantity></div>
                                    </div>
                                    <input id=addProduct class="i-button no-margin" value=+ type=button>
                                    <div class=clearfix></div>
                                </section>
                                <section>
                                    <div class=section-left-s><label for="select">Chosen Items</label></div>
                                    <div class=section-right>
                                        <div class=section-input>
                                            <div class="chzn-container chzn-container-multi" style=width:360px>
                                                <ul class=chzn-choices></ul>
                                            </div>
                                        </div>
                                    </div>
                                    <div class=clearfix></div>
                                </section>
                                <section>
                                    <div class=section-left-s><label>Partial Value</label></div>
                                    <div class=section-right>
                                        <div class=section-input><input id=txtPartialValue class=i-text value=0
                                                                        disabled></div>
                                    </div>
                                    <div class=clearfix></div>
                                </section>
                                <section><input id=addBackBtn class="i-button no-margin" value="<--" type=button
                                                style=display:none> <input class="i-button no-margin" value=Save
                                                                           type=submit></section>
                            </fieldset>
                            <fieldset style=display:none>
                                <section>
                                    <div class=section-left-s><label for="select">Payment Method</label></div>
                                    <div class=section-right>
                                        <div class=section-input><select class=i-select
                                                                         data-placeholder="choose a payment method..."
                                                                         id=cmbPayment name=cmbPayment tabindex=1>
                                            <option value=""></option>
                                            <c:forEach var="p" items="${paymentMethodList}">
                                                <option value="${p.paymentMethodId}">${p.name}</option>
                                            </c:forEach>
                                            </select></div>
                                    </div>
                                    <div class=clearfix></div>
                                </section>
                                <section>
                                    <div class=section-left-s><label>Total Value</label></div>
                                    <div class=section-right>
                                        <div class=section-input><input id=txtTotalValue class=i-text disabled></div>
                                    </div>
                                    <div class=clearfix></div>
                                </section>
                                <section><input id=backFinal class="i-button no-margin" value="<--" type=button> <input
                                        class="i-button no-margin" value=Finish type=submit></section>
                            </fieldset>
                            <input id=items type=hidden name=items> <input id=orderId type=hidden name=id> <input
                                id=action type=hidden value=addOrder name=action></form>
                    </div>
                </div>
                <div class=clearfix></div>
                <div class=box-holder-one-half>
                    <div class="box-element first">
                        <div class=box-head><span class=shopping-16></span>
                            <h3>Pending Orders</h3><a class=collapsable href=""></a></div>
                        <div class="box-content no-padding">
                            <fieldset><c:forEach items="${pendingOrderList}" var="o">
                                <section class="orders" id="${o.orderId}" total="${o.totalValue}"><span class="h"><a
                                        class="finishOrder">Finish</a></span> <span class="h"><a
                                        class="editOrder">Edit</a></span><h4>Order nr. ${o.orderId}</h4>
                                    <div class="left">
                                        <div class="orders-icon"></div>
                                    </div>
                                    <div class="data-container">
                                        <div class="data">Value <span class="state">${o.totalValue}</span></div>
                                        <div class="data">Client: <b>${o.client.name}</b> <span
                                                class="contact">${o.client.email}</span></div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section>
                                </c:forEach></fieldset>
                        </div>
                    </div>
                </div>
                <div class=box-holder-one-half>
                    <div class="box-element last">
                        <div class=box-head><span class=shopping-16></span>
                            <h3>Completed Orders</h3><a class=collapsable href=""></a></div>
                        <div class="box-content no-padding">
                            <fieldset><c:forEach items="${completedOrderList}" var="o">
                                <section class="orders" id="${o.orderId}" total="${o.totalValue}"><h4>Order
                                    nr. ${o.orderId}</h4>
                                    <div class="left">
                                        <div class="orders-icon"></div>
                                    </div>
                                    <div class="data-container">
                                        <div class="data">Value <span class="state">${o.totalValue}</span></div>
                                        <div class="data">Client: <b>${o.client.name}</b> <span
                                                class="contact">${o.client.email}</span></div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section>
                                </c:forEach></fieldset>
                        </div>
                    </div>
                </div>
                <div class=clearfix></div>
            </div>
        </div>
    </div>
    <div class=clearfix></div>
</div>
