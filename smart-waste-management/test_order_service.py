#!/usr/bin/env python3
"""
订单服务功能测试脚本
测试所有接口功能是否正常工作
"""

import requests
import json
import time

# 订单服务基础URL
BASE_URL = "http://localhost:8003/order"

def test_create_order():
    """测试创建订单接口"""
    print("=== 测试创建订单 ===")
    
    url = f"{BASE_URL}/orders"
    data = {
        "userId": 1,
        "stationId": 1,
        "weight": 5.5
    }
    
    try:
        response = requests.post(url, json=data)
        if response.status_code == 200:
            result = response.json()
            print(f"✅ 创建订单成功")
            print(f"   订单ID: {result.get('id')}")
            print(f"   订单状态: {result.get('status')}")
            return result.get('id')
        else:
            print(f"❌ 创建订单失败: {response.status_code}")
            print(f"   响应内容: {response.text}")
            return None
    except Exception as e:
        print(f"❌ 创建订单异常: {e}")
        return None

def test_get_order_detail(order_id):
    """测试查询订单详情接口"""
    print("\n=== 测试查询订单详情 ===")
    
    url = f"{BASE_URL}/orders/{order_id}"
    
    try:
        response = requests.get(url)
        if response.status_code == 200:
            result = response.json()
            print(f"✅ 查询订单详情成功")
            print(f"   订单ID: {result.get('id')}")
            print(f"   用户ID: {result.get('userId')}")
            print(f"   重量: {result.get('weight')}")
            print(f"   状态: {result.get('status')}")
            return True
        else:
            print(f"❌ 查询订单详情失败: {response.status_code}")
            return False
    except Exception as e:
        print(f"❌ 查询订单详情异常: {e}")
        return False

def test_update_order_status(order_id):
    """测试更新订单状态接口"""
    print("\n=== 测试更新订单状态 ===")
    
    url = f"{BASE_URL}/orders/{order_id}/status"
    params = {"status": "COMPLETED"}
    
    try:
        response = requests.put(url, params=params)
        if response.status_code == 200:
            result = response.json()
            print(f"✅ 更新订单状态成功")
            print(f"   更新结果: {result.get('success')}")
            print(f"   消息: {result.get('message')}")
            return result.get('success', False)
        else:
            print(f"❌ 更新订单状态失败: {response.status_code}")
            return False
    except Exception as e:
        print(f"❌ 更新订单状态异常: {e}")
        return False

def test_get_order_statistics():
    """测试获取订单统计接口"""
    print("\n=== 测试获取订单统计 ===")
    
    url = f"{BASE_URL}/orders/statistics"
    
    try:
        response = requests.get(url)
        if response.status_code == 200:
            result = response.json()
            print(f"✅ 获取订单统计成功")
            print(f"   总订单数: {result.get('totalOrders', 0)}")
            print(f"   待处理订单: {result.get('pendingOrders', 0)}")
            print(f"   已完成订单: {result.get('completedOrders', 0)}")
            print(f"   已取消订单: {result.get('cancelledOrders', 0)}")
            print(f"   总重量: {result.get('totalWeight', 0)}")
            return True
        else:
            print(f"❌ 获取订单统计失败: {response.status_code}")
            return False
    except Exception as e:
        print(f"❌ 获取订单统计异常: {e}")
        return False

def test_get_orders_by_status():
    """测试根据状态查询订单接口"""
    print("\n=== 测试根据状态查询订单 ===")
    
    url = f"{BASE_URL}/orders/status/COMPLETED"
    
    try:
        response = requests.get(url)
        if response.status_code == 200:
            result = response.json()
            print(f"✅ 根据状态查询订单成功")
            print(f"   查询到 {len(result)} 个已完成订单")
            if len(result) > 0:
                print(f"   第一个订单ID: {result[0].get('id')}")
            return True
        else:
            print(f"❌ 根据状态查询订单失败: {response.status_code}")
            return False
    except Exception as e:
        print(f"❌ 根据状态查询订单异常: {e}")
        return False

def test_get_order_list():
    """测试查询订单列表接口"""
    print("\n=== 测试查询订单列表 ===")
    
    url = f"{BASE_URL}/orders"
    params = {"page": 1, "size": 10}
    
    try:
        response = requests.get(url, params=params)
        if response.status_code == 200:
            result = response.json()
            print(f"✅ 查询订单列表成功")
            print(f"   当前页: {result.get('current', 1)}")
            print(f"   每页大小: {result.get('size', 10)}")
            print(f"   总记录数: {result.get('total', 0)}")
            print(f"   总页数: {result.get('pages', 0)}")
            print(f"   记录数: {len(result.get('records', []))}")
            return True
        else:
            print(f"❌ 查询订单列表失败: {response.status_code}")
            return False
    except Exception as e:
        print(f"❌ 查询订单列表异常: {e}")
        return False

def test_full_workflow():
    """测试完整工作流程"""
    print("\n=== 测试完整工作流程 ===")
    
    url = f"{BASE_URL}/orders/test/full"
    
    try:
        response = requests.get(url)
        if response.status_code == 200:
            result = response.json()
            print(f"✅ 完整工作流程测试成功")
            print(f"   测试结果: {result.get('success')}")
            print(f"   消息: {result.get('message')}")
            
            steps = result.get('steps', {})
            for step_name, step_result in steps.items():
                print(f"   {step_name}: {step_result}")
            
            return result.get('success', False)
        else:
            print(f"❌ 完整工作流程测试失败: {response.status_code}")
            return False
    except Exception as e:
        print(f"❌ 完整工作流程测试异常: {e}")
        return False

def main():
    """主测试函数"""
    print("订单服务功能测试开始...")
    print(f"服务地址: {BASE_URL}")
    print("=" * 50)
    
    # 等待服务完全启动
    print("等待服务启动...")
    time.sleep(2)
    
    # 测试创建订单
    order_id = test_create_order()
    
    if order_id:
        # 测试查询订单详情
        test_get_order_detail(order_id)
        
        # 测试更新订单状态
        test_update_order_status(order_id)
        
        # 测试获取订单统计
        test_get_order_statistics()
        
        # 测试根据状态查询订单
        test_get_orders_by_status()
        
        # 测试查询订单列表
        test_get_order_list()
        
        # 测试完整工作流程
        test_full_workflow()
    
    print("\n" + "=" * 50)
    print("订单服务功能测试完成！")

if __name__ == "__main__":
    main()