<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div id="body-section" style="display: none">
    <div id="left-menu">
        <ul>
            <li><a href="FrontControllerServlet?action=orders" class="shopping-16">Orders</a></li>
            <li class="active"><a href="" class="widgets-16">Products</a></li>
            <li><a href="FrontControllerServlet?action=customers" class="profile-16">Customers</a></li>
        </ul>
        <div class="clearfix"></div>
    </div>
    <div id="content-container">
        <div id="content">
            <div>
                <div class="box-element">
                    <div class="box-head"><span class="widgets-16"></span><h3>Product List</h3><a href="" class="collapsable"></a></div>
                    <div class="box-content no-padding grey-bg">
                        <table cellpadding="0" cellspacing="0" border="0" class="display" id="datatable">
                            <thead>
                            <tr>
                                <th>Name</th>
                                <th>Description</th>
                                <th>Price</th>
                                <th>Stock</th>
                                <th>Available</th>
                                <th></th>
                                <th></th>
                            </tr>
                            </thead>
                            <tbody>
                            <c:forEach var="p" items="${productList}">
                                <tr id="${p.productId}">
                                    <td class="center">${p.name}</td>
                                    <td class="center">${p.description}</td>
                                    <td class="center">${p.price}</td>
                                    <td class="center">${p.stock.quantity}</td>
                                    <td class="center">${p.stock.availableQuantity}</td>
                                    <td class="center"><a class="editProduct">Edit</a></td>
                                    <td class="center"><a class="deleteProduct">Delete</a></td>
                                </tr>
                            </c:forEach>
                            </tbody>
                        </table>
                        <div class="clearfix"></div>
                    </div>
                </div>
                <div class="box-element">
                    <div class="box-head"><span class="forms-16"></span><h3 id="boxText">Add Product</h3><a href="" class="collapsable"></a></div>
                    <div class="box-content no-padding">
                        <form id="product-form" method="" action="" class="i-validate">
                            <fieldset>
                                <section>
                                    <div class="section-left-s">
                                        <label for="textName">Name</label>
                                    </div>
                                    <div class="section-right">
                                        <div class="section-input"><input type="text" name="name" id="textName" class="i-text required"></input></div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <div class="section-left-s">
                                        <label for="textDescription">Description</label>
                                    </div>
                                    <div class="section-right">
                                        <div class="section-input"><textarea id="textDescription" name="description" style="overflow: hidden;" class="i-text i-textarea-auto required"></textarea></div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <div class="section-left-s">
                                        <label for="textPrice">Price</label>
                                    </div>
                                    <div class="section-right">
                                        <div class="section-input"><input type="text" name="price" id="textPrice" class="i-text required"></input></div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <div class="section-left-s">
                                        <label for="textStock">Quantity in Stock</label>
                                    </div>
                                    <div class="section-right">
                                        <div class="section-input"><input type="text" name="quantity" id="textStock" class="i-text required"></input></div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <input type="button" style="display:none" id="addBackBtn" class="i-button no-margin" value="<--" />
                                    <input type="submit" id="" class="i-button no-margin" value="Save" />
                                </section>
                                <input type="hidden" name="id" id="productId" value="">
                                <input type="hidden" name="action" id="action" value="addProduct">
                            </fieldset>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <div class="clearfix"></div>
</div>
